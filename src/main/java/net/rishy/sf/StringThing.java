package net.rishy.sf;

import java.util.Arrays;
import java.util.Locale;

public class StringThing {

    public static void main(String[] args) {

        System.out.println("The first occurrence is " + firstOccurrence("Mississippi", "ss")); //should return 2
        System.out.println("The second occurrence is " + secondOccurrence("Mississippi", "ss")); //should return 5
        System.out.println("The second word is " + secondWord("I love Computer Science!"));
        System.out.println("The phrase without leading and trailing spaces is " + removeTrailing("   There are spaces before   "));
        System.out.println("The phrase without center spaces but keeps leading and trailing is " + removeCenterSpaces("  There are spaces after  "));
        System.out.println("The phrase with weird capitalization is " + weirdCaps("Abraham Lincoln High School"));
        
    }

    /**
     * Returns the index of the first occurrence of the substring in the phrase
     * 
     * @param phrase
     * @param substring
     * @return int the index or location 
     */
    public static int firstOccurrence(String phrase, String substring)
    {
        int location = -1;
        // assign location to the first occurrence of substring in the phrase
        return phrase.indexOf(substring);
    }

    /**
     * Returns the index of second occurrence of the substring in the phrase
     * Note that it may or may not be the last substring
     * 
     * @param phrase
     * @param substring
     * @return int the index or location
     */
    public static int secondOccurrence(String phrase, String substring)
    {
        int theFirstOne = phrase.indexOf(substring);
        return phrase.indexOf(substring, theFirstOne + substring.length());
    }

    /**
     * Return the 2nd word of a 4 word phrase.  Each word can be of different lengths.
     * 
     * @param phrase
     * @return String just the 2nd word
     */
    public static String secondWord(String phrase)
    {
        return phrase.split("\\s+")[1];
    }

    /**
     * Return the phrase with no leading or trailing spaces
     * 
     * @param phrase
     * @return phrase with just the leading and trailing spaces removed
     */
    public static String removeTrailing(String phrase)
    {
        return phrase.stripTrailing().stripLeading();
    }


    /**
     * Assign phraseWithNoCenterSpaces to the phrase but with center spaces removed
     * Keep the leading and trailing spaces.
     * Precondition: phrase is always 4 words with one space between
     * 
     * @return String with center spaces (between the words) removed
     */
    public static String removeCenterSpaces(String phrase)
    {
        String[] words = phrase.split("\\s+",0);
        String[] betterWords = Arrays.stream(words)
                .filter(item -> !item.isEmpty())
                .toArray(String[]::new);
        int outer = phrase.indexOf(betterWords[0]);
        String lead = phrase.substring(0,outer);
        int size = betterWords[3].length();
        int inner = phrase.indexOf(betterWords[3]);
        String trail = phrase.substring(inner + size);
        return String.format("%s%s%s%s%s%s",lead,betterWords[0],betterWords[1],betterWords[2],betterWords[3],trail);
    }

    /**
     *         
     * assign to weirdCaps the capitalization as described below:
     * If phrase is "George Washington High School", for example, then weirdCaps is
     * george WASHINGTON high SCHOOL
     * * Precondition: phrase is always 4 words with one space between
     * 
     * @param phrase
     * @return String with weird caps
     */
    public static String weirdCaps(String phrase)
    {

        String[] words = phrase.split("\\s+");
        String word1 = words[0].toLowerCase();
        String word2 = words[1].toUpperCase();
        String word3 = words[2].toLowerCase();
        String word4 = words[3].toUpperCase();
        return String.format("%s %s %s %s", word1, word2, word3, word4);
    }

}
