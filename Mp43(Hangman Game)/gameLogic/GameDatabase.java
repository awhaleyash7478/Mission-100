package gameLogic;

import java.util.HashMap;
import java.util.Random;

public class GameDatabase {
    int prevRandomNum=0;
     HashMap<Integer, HashMap<String, String>> words = new HashMap<>();
 HashMap <String ,String>selected =new HashMap<>();
 
    public GameDatabase()
    {
       
words.put(1, new HashMap<>());
words.get(1).put("JAVA", "A popular programming language");

words.put(2, new HashMap<>());
words.get(2).put("TIGER", "A powerful wild animal");

words.put(3, new HashMap<>());
words.get(3).put("APPLE", "A red or green fruit");

words.put(4, new HashMap<>());
words.get(4).put("PYTHON", "A programming language named after a snake");

words.put(5, new HashMap<>());
words.get(5).put("ELEPHANT", "The largest land animal");

words.put(6, new HashMap<>());
words.get(6).put("OCEAN", "A huge body of salt water");

words.put(7, new HashMap<>());
words.get(7).put("GUITAR", "A musical instrument with strings");

words.put(8, new HashMap<>());
words.get(8).put("PLANET", "A celestial body orbiting a star");

words.put(9, new HashMap<>());
words.get(9).put("DIAMOND", "A precious and extremely hard gemstone");

words.put(10, new HashMap<>());
words.get(10).put("RAINBOW", "A colorful arc seen after rain");

words.put(11, new HashMap<>());
words.get(11).put("BUTTERFLY", "An insect with colorful wings");

words.put(12, new HashMap<>());
words.get(12).put("VOLCANO", "A mountain that can erupt lava");

words.put(13, new HashMap<>());
words.get(13).put("KANGAROO", "An Australian animal with a pouch");

words.put(14, new HashMap<>());
words.get(14).put("KEYBOARD", "An input device used with computers");

words.put(15, new HashMap<>());
words.get(15).put("MOUNTAIN", "A very high natural elevation");

words.put(16, new HashMap<>());
words.get(16).put("DOLPHIN", "An intelligent marine mammal");

words.put(17, new HashMap<>());
words.get(17).put("LIBRARY", "A place where you borrow books");

words.put(18, new HashMap<>());
words.get(18).put("ROBOT", "A machine that performs tasks automatically");

words.put(19, new HashMap<>());
words.get(19).put("CHOCOLATE", "A sweet treat made from cocoa");

words.put(20, new HashMap<>());
words.get(20).put("SATELLITE", "An object that orbits a planet");

words.put(21, new HashMap<>());
words.get(21).put("PYRAMID", "An ancient structure with triangular sides");

words.put(22, new HashMap<>());
words.get(22).put("UMBRELLA", "An object used to protect yourself from rain");

words.put(23, new HashMap<>());
words.get(23).put("ZEBRA", "An animal with black and white stripes");

words.put(24, new HashMap<>());
words.get(24).put("TELESCOPE", "An instrument used to observe distant objects");

words.put(25, new HashMap<>());
words.get(25).put("DICTIONARY", "A book containing word meanings");

words.put(26, new HashMap<>());
words.get(26).put("AIRPLANE", "A vehicle that flies in the sky");

words.put(27, new HashMap<>());
words.get(27).put("CAMERA", "A device used to capture photographs");

words.put(28, new HashMap<>());
words.get(28).put("CASTLE", "A large fortified building");

words.put(29, new HashMap<>());
words.get(29).put("COMPASS", "An instrument used to find directions");

words.put(30, new HashMap<>());
words.get(30).put("DESERT", "A dry region with very little rainfall");

words.put(31, new HashMap<>());
words.get(31).put("GALAXY", "A huge collection of stars");

words.put(32, new HashMap<>());
words.get(32).put("HOSPITAL", "A place where sick people receive treatment");

words.put(33, new HashMap<>());
words.get(33).put("IGLOO", "A shelter traditionally made from snow");

words.put(34, new HashMap<>());
words.get(34).put("JUNGLE", "A dense tropical forest");

words.put(35, new HashMap<>());
words.get(35).put("LANTERN", "A portable source of light");

words.put(36, new HashMap<>());
words.get(36).put("MICROSCOPE", "An instrument used to see tiny objects");

words.put(37, new HashMap<>());
words.get(37).put("NECKLACE", "An ornament worn around the neck");

words.put(38, new HashMap<>());
words.get(38).put("ORCHESTRA", "A large group of musicians");

words.put(39, new HashMap<>());
words.get(39).put("PENGUIN", "A flightless bird");

words.put(40, new HashMap<>());
words.get(40).put("QUARTZ", "A common mineral found in rocks");

words.put(41, new HashMap<>());
words.get(41).put("ROCKET", "A vehicle used to travel into space");

words.put(42, new HashMap<>());
words.get(42).put("SHADOW", "A dark shape created when light is blocked");

words.put(43, new HashMap<>());
words.get(43).put("TURTLE", "A reptile protected by a hard shell");

words.put(44, new HashMap<>());
words.get(44).put("UNICORN", "A mythical horse-like creature with one horn");

words.put(45, new HashMap<>());
words.get(45).put("WATERFALL", "Water flowing over a steep edge");

words.put(46, new HashMap<>());
words.get(46).put("XYLOPHONE", "A musical instrument with wooden bars");

words.put(47, new HashMap<>());
words.get(47).put("YACHT", "A luxury boat used for sailing");

words.put(48, new HashMap<>());
words.get(48).put("ZIPPER", "A fastening device used on clothes and bags");

words.put(49, new HashMap<>());
words.get(49).put("AVALANCHE", "A sudden flow of snow down a mountain");

words.put(50, new HashMap<>());
words.get(50).put("LIGHTNING", "A bright electrical flash during a storm");
}

    


    public int  generateRandomNum()
    {
        
        Random random =new Random();
        int randNum=random.nextInt(50)+1;
     
    while (prevRandomNum == randNum) {
        randNum = random.nextInt(50) + 1;
    }

    prevRandomNum = randNum;
        

        return  randNum;
    }
    
    public  HashMap<String, String> getWord()
    {
      int randNum=generateRandomNum();
     
        String word;
        String hint;

            
        selected.clear();
             selected.putAll(words.get(randNum));
          
            //  word = selected.keySet().iterator().next();
            //  hint=selected.get(word);
            return  selected;

            
            
   
        

        

        
}
}