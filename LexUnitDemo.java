import java.util.Scanner;

public class LexUnitDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Start with a small array of size 2 so resizing is easy to trigger
        LexUnit[] units = new LexUnit[2];
        int unitCount = 0;

        // 1. Test default constructor, setWordForm, getWordForm, addSynonym (3+ to resize),
        //    getNumSynonyms, and getSynonyms
        LexUnit testUnit = new LexUnit();
        testUnit.setWordForm("sample");
        testUnit.addSynonym("example");
        testUnit.addSynonym("instance");
        testUnit.addSynonym("specimen"); // Triggers synonym array resizing (3rd synonym)

        System.out.println("Method check -> Word: " + testUnit.getWordForm()
                + ", Count: " + testUnit.getNumSynonyms());
        String[] syns = testUnit.getSynonyms();
        System.out.print("Copied synonyms array: ");
        for (int i = 0; i < syns.length; i++) {
            System.out.print(syns[i] + " ");
        }
        System.out.println("\n");

        // 2. Repeatedly prompt the user to enter wordForms and their synonyms
        while (true) {
            System.out.print("Enter a wordForm (or press Enter / type 'done' to finish): ");
            String word = scanner.nextLine().trim();

            if (word.isEmpty() || word.equalsIgnoreCase("done")) {
                break;
            }

            // Test parameterized constructor
            LexUnit current = new LexUnit(word);

            while (true) {
                System.out.print("Enter a synonym for '" + word + "' (or press Enter to finish synonyms): ");
                String syn = scanner.nextLine().trim();

                if (syn.isEmpty()) {
                    break;
                }
                current.addSynonym(syn);
            }

            // Resize LexUnit[] array if full
            if (unitCount == units.length) {
                LexUnit[] bigger = new LexUnit[units.length * 2];
                for (int i = 0; i < units.length; i++) {
                    bigger[i] = units[i];
                }
                units = bigger;
            }

            units[unitCount] = current;
            unitCount++;
        }

        // 3. Print all LexUnits in the array (calls toString automatically)
        System.out.println("\nYou entered the following LexUnits:");
        for (int i = 0; i < unitCount; i++) {
            System.out.println(units[i]);
        }

        scanner.close();
    }
}