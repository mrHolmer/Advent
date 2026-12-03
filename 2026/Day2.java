public class Day2 {
    public static void main(String[] args) {
        String program = "yvrybrryrbobrovvbrbrvovooyvrvrbbbvybborrbrbbbrryoyorbrbybrbvbvbrobrobrvoorbrvyvvvboboborvvvrryrobyovvobbyyyrorryvyvoyovybbrvrvvbyvroyrvvobvobvoyyrrvbooobbvovbvbboroobbvbbvvbryybrooybrvryobroboovrvvrbobbryrobvobbborrovyvvvbrrrybrvvvyrovvvvoororvoobbbbbyvooyvvovvooroovvvrybbvvrrbyvrooororboyyrvooyvboorvobbbbobrrrbvobvvbrvvvorrrvobvyovvvbyrrovbbboroovrroovoyrrrrvooybrbybrbbvboooobvvobyvyrrrbvbobbrybovbbvbvoobbvbrrvbyvobbbboorrvyorvvvvobrrvroovrrrrrbbobbvyrbvvrrvoorvrvrovobybvrbbvbbyvrvbrrbbyooroybbboorrrvbvbvoybyvbbyborrvvrbboyvrrvrbbvybrbvbyvybyybvbrbrvrbyrbrobobrbrovbvvvyvbyobrvobvrvryryvvrbvyrobbovbovryooroybbbvvvbbbbrvybbbrrorvvorrbobyybbrovyvrbbbrorvvyvvvvrrobyvrvbyvbbbrroorvvbvvvbbrrbyrrrbvbvrbrybroboobrrvbbvbrobyrbvbbbvbbybborrvbrrryyrrvbvybyorbbvoyrbyboobrbybroobbvbbbobbybovoooroovvvobyrovrybryovrryyorrbbbrbbyrrrroorrvvbovvvorbbyroybvrrobyvroyoyyrryrorrrbvvbyvobbbovbybyrvrryrvvbobbyobyybroyvvrrvrvboyvorvyyoboobryvbobbbrvbvyvrvyvb";
        //String program = "vvvvvv";
        String colors = "roygbv";
        int distance = 0;
        int location = 0;
        for (int i = 0; i < program.length(); i++) {
            String instruction = program.substring(i, i + 1);
            int nextLocation = colors.indexOf(instruction);
            // if (nextLocation == location) distance += 6;
            if (nextLocation > location) distance += nextLocation - location;
            else distance += 6 - (location - nextLocation);
            location = nextLocation;
        }
        System.out.println(distance);
        System.out.println(count(program, "r"));
        System.out.println(count(program, "o"));
        System.out.println(count(program, "y"));
        System.out.println(count(program, "g"));
        System.out.println(count(program, "b"));
        System.out.println(count(program, "v"));
        System.out.println(211 * 6 + 5 + 6 * 203 + 5 + 6 * 247 + 4 + 6 * 114 + 5 + 6 * 169);
    }
    public static int count(String program, String color) {
        int count = 0;
        for (int i = 0; i < program.length(); i++) {
            String letter = program.substring(i, i + 1);
            if (letter.equals(color)) {
                count++;
            }
        }
        return count;
    }
}