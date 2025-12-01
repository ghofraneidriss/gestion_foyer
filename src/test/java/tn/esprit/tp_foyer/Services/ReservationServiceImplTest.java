package tn.esprit.tp_foyer.Services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import tn.esprit.tp_foyer.Entities.Chambre;
import tn.esprit.tp_foyer.Entities.Reservation;
import tn.esprit.tp_foyer.Repositories.ChambreRepository;
import tn.esprit.tp_foyer.Repositories.ReservationRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ReservationServiceImplTest {

    @Mock
    ReservationRepository reservationRepository;

    @Mock
    ChambreRepository chambreRepository;

    @InjectMocks
    ReservationServiceImpl reservationService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void reserveChambre_setsChambreAndValid() {
        Chambre chambre = new Chambre(); chambre.setIdChambre(10L);
        when(chambreRepository.findById(10L)).thenReturn(Optional.of(chambre));
        when(reservationRepository.save(any(Reservation.class))).thenAnswer(i -> i.getArgument(0));

        Reservation toSave = new Reservation();
        Reservation saved = reservationService.reserveChambre(10L, toSave);

        assertNotNull(saved);
        assertTrue(Boolean.TRUE.equals(saved.getEstValide()));
        assertEquals(10L, saved.getChambre().getIdChambre());
        verify(reservationRepository).save(saved);
    }

    @Test
    void cancelReservation_clearsChambreBackReference() {
        Chambre chambre = new Chambre(); chambre.setIdChambre(11L);
        Reservation res = new Reservation(); res.setIdReservation(20L); res.setChambre(chambre); res.setEstValide(true);
        // set chambre back-reference to this reservation
        chambre.setReservation(res);

        when(reservationRepository.findById(20L)).thenReturn(Optional.of(res));
        when(reservationRepository.save(any(Reservation.class))).thenAnswer(i -> i.getArgument(0));
        when(chambreRepository.save(any(Chambre.class))).thenAnswer(i -> i.getArgument(0));

        Reservation cancelled = reservationService.cancelReservation(20L);

        assertFalse(Boolean.TRUE.equals(cancelled.getEstValide()));
        assertNull(cancelled.getChambre());
        // after cancellation chambre reservation should be null
        assertNull(chambre.getReservation());
        verify(chambreRepository).save(chambre);
    }
}

