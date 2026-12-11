
package utilityClass;

import java.util.Random;

public class PersonalDetailsUtil {

    static Random random = new Random();

    static String[] firstNames = {
    	    "ANURAG", "RAHUL", "AMIT", "ROHIT", "VIKAS",
    	    "AKASH", "KARAN", "NITIN", "VARUN", "MOHIT",
    	    "ARJUN", "VIVEK", "SAURABH", "DEEPAK", "MANISH",
    	    "ABHISHEK", "ADITYA", "SHUBHAM", "GAURAV", "RISHABH",
    	    "HARSH", "KUNAL", "TARUN", "PRASHANT", "ASHISH",
    	    "RAJESH", "RAVI", "ANKIT", "SUMIT", "NAVEEN"
    	};

    	static String[] middleNames = {
    	    "KUMAR", "SINGH", "RAJ", "CHANDRA", "PRASAD",
    	    "KANT", "MOHAN", "PRAKASH", "NATH", "DEV",
    	    "KISHORE", "SHANKAR", "DAYAL", "DAS", "LAL",
    	    "KRISHNA", "GOPAL", "MURARI", "BHARAT", "VEER",
    	    "NARAYAN", "RANJAN", "KESHAV", "ANAND", "MADHAV",
    	    "KAPIL", "VIKRAM", "JITENDRA", "MAHENDRA", "OM"
    	};

    	static String[] lastNames = {
    	    "TIWARI", "SHARMA", "VERMA", "GUPTA", "SINGH",
    	    "MISHRA", "YADAV", "DUBEY", "JAIN", "AGARWAL",
    	    "SRIVASTAVA", "TRIPATHI", "PANDEY", "CHAUBEY", "PATHAK",
    	    "SHUKLA", "UPADHYAY", "CHAUHAN", "THAKUR", "RAJPUT",
    	    "MALHOTRA", "SAXENA", "KAPOOR", "MEHTA", "ARORA",
    	    "KHANNA", "BANSAL", "GOYAL", "TOMAR", "RATHORE"
    	};
    	
    	static String[] validPincodes = {
    		    "110001", "110005", "110016", "110024", "110027",
    		    "110048", "110075", "201301", "201303", "201304",
    		    "201305", "201307", "201309", "122001", "122002",
    		    "122003", "122009", "122010", "122011", "122018",
    		    "201001", "201310", "208001", "221001", "226001"
    		};

    public static String getRandomFirstName() {
        return firstNames[random.nextInt(firstNames.length)];
    }

    public static String getRandomMiddleName() {
        return middleNames[random.nextInt(middleNames.length)];
    }

    public static String getRandomLastName() {
        return lastNames[random.nextInt(lastNames.length)];
    }

    public static String getRandomAddress() {
        int houseNumber = random.nextInt(900) + 100;
        return houseNumber + ", Sector " + (random.nextInt(100) + 1)
                + ", Main Road";
    }

    public static String getRandomPincode() {
        return validPincodes[random.nextInt(20)];
    }
}
