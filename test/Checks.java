import com.sbbc.utility.SBBCUtility;
import com.sbbc.model.*;

public class Checks {
    private static void reject(String record) {
        try {
            SBBCUtility.parsePlayerDetails(record);
            throw new AssertionError(record);
        } catch (IllegalArgumentException | ArithmeticException expected) {
            // The parser should reject incomplete or impossible records.
        }
    }

    public static void main(String[] args) {
        Player batter = SBBCUtility.parsePlayerDetails("HYDE1234A:Sam R:2:100:51:South:Batsman:1:1");
        assert batter instanceof Batsman && batter.getRunScored() == 151;
        assert batter.getStarRating() == 0.30;
        Player bowler = SBBCUtility.parsePlayerDetails("HYDE1234B:Lee:1:4:East:Bowler:2:1");
        assert bowler instanceof Bowler && bowler.getStarRating() == 0.20;
        Player boundary = SBBCUtility.parsePlayerDetails(
                "HYDE1234A:Sam R:5:49:50:99:100:201:South:Batsman:2:2");
        assert boundary.getStarRating() == 1.50;
        reject("HYDE1234A:Sam R:1:4:South:Batsman:5:9");
        reject("HYDE1234A:Sam R:1:100:South:Batsman:1:1");
        reject("HYDE1234A:Sam R:2:50:50:South:Batsman:1:0");
        reject("HYDE1234A:Sam R:1:99:South:Batsman:0:0");
        reject("");
        reject("HYDE1234B:Lee:1:East:Bowler:2:1");
        reject("HYDE1234B:Lee:1:-4:East:Bowler:2:1");
        reject("HYDE1234B:Lee:1:4:East:Unknown:2:1");
        reject("HYDE1234B:Lee:2:2147483647:1:East:Bowler:2:1");
        System.out.println("Player checks passed");
    }
}
