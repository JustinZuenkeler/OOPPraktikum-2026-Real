package business;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class MoebelstueckeTest {
	private Moebelstueck moebelstueck;
	@BeforeEach                     
    void setUp() throws Exception {
		this.moebelStueck = new Moebelstueck("Sofa", "Wohnzimmer", "modern", 600.0f, ["Holz"]);
    }
	
	@AfterEach
	
	void tearDown() throws Exception {
		this.moebelstueck = null;
	}
	
	@Test
	void test() {
		assertTrue(this.moebelstueck.getName() == "Sofa");
	}

}




