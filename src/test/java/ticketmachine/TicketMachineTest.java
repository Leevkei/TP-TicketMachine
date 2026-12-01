package ticketmachine;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class TicketMachineTest {
	private static final int PRICE = 50; // Une constante

	private TicketMachine machine; // l'objet à tester

	@BeforeEach
	public void setUp() {
		machine = new TicketMachine(PRICE); // On initialise l'objet à tester
	}

	@Test
	// On vérifie que le prix affiché correspond au paramètre passé lors de
	// l'initialisation
	// S1 : le prix affiché correspond à l’initialisation.
	void priceIsCorrectlyInitialized() {
		// Paramètres : valeur attendue, valeur effective, message si erreur
		assertEquals(PRICE, machine.getPrice(), "Initialisation incorrecte du prix");
	}

	@Test
	// S2 : la balance change quand on insère de l’argent
	void insertMoneyChangesBalance() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN On insère de l'argent
		machine.insertMoney(10);
		machine.insertMoney(20);
		// THEN La balance est mise à jour, les montants sont correctement additionnés
		assertEquals(10 + 20, machine.getBalance(), "La balance n'est pas correctement mise à jour");
	}
	@Test
	//S3:
	void noTicketPrintedIfNotEnoughMoney() {
		machine.insertMoney(PRICE -1);
		assertFalse(machine.printTicket(), "Le ticket ne devrait pas être imprimé si la balance est insuffisante");
		assertEquals(PRICE -1, machine.getBalance(), "La balance ne devrait pas changer si le ticket n'est pas imprimé");
	}
	@Test
	//S4:
	void ticketPrintedIfEnoughMoney() {
		machine.insertMoney(PRICE);
		assertTrue(machine.printTicket(), "Le ticket devrait être imprimé si le montant est suffisant");
	}
	@Test
	//S5:
	void balanceDecreasesWhenTicketPrinting() {
		machine.insertMoney(PRICE + 20);
		machine.printTicket();
		assertEquals(20, machine.getBalance(), "La balance doit être décrémentée du prix du ticket");

	}
	//Suite:
	@Test
	void canPrintSeveralTickets() {
		machine.insertMoney(PRICE * 2);
		assertTrue(machine.printTicket());
		assertTrue(machine.printTicket());
		assertEquals(0,machine.getBalance());
		assertFalse(machine.printTicket(), "Pas assez d'argent pour un 3e ticket");
	}
	//S6:
	@Test
	void totalUpdatedWhenTicketPrinting() {
		machine.insertMoney(PRICE);
		assertEquals(0, machine.getTotal(), "Le total ne doit pas changer avant l'impression");
		machine.printTicket();
		assertEquals(PRICE, machine.getTotal(), "Le total doit être mis à jour après l'impression");
	}
	//Suite de S6:
	@Test
	void totalNotUpdatedIfNoTicket(){
		machine.insertMoney(PRICE - 1);
		machine.printTicket();
		assertEquals(0, machine.getTotal(), "Le total ne doit pas changer si le ticket n'est pas imprimé");
	}
	//S7:
	@Test
	void refundGivesBackBalance() {
		machine.insertMoney(PRICE + 30);
		machine.printTicket();
		assertEquals(30, machine.refund(), "la methode refund() doit rendre la balance restante");
	}
	//S8:
	@Test
	void refundResetsBalance() {
		machine.insertMoney(30);
		machine.refund();
		assertEquals(0, machine.getBalance(), "la balance doit être remise à zéro après l'appel a la methode refund()");

	}
	//S9:
	@Test
	void cannotInsertANegativeAmount() {
		assertThrows(IllegalArgumentException.class, () -> machine.insertMoney(-1), "On ne peut pas inserer un montant negatif !");
		assertEquals(0,machine.getBalance(), "La balance ne doit pas changer!");
	}
	//S10:
	@Test
	void cannotCreateMachineWithNegativePrice() {
		assertThrows(IllegalArgumentException.class, () -> new TicketMachine(-1), "On ne peut pas créer une machine qui delivre des tickets dont le prix est negatif !");
	}





}
