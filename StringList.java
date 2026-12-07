public class StringList {

    private static final int INITIAL_SIZE = 3;    // initial size if none is given in the constructor
    private int numElements;                      // number of elements currently in the list
    protected static String[] list;               // array holding the list elements
    
    /**
     * Constructs an empty StringList with the default initial size.
     */
    public StringList()
    {
        numElements = 0;
        list = new String[INITIAL_SIZE];
    }
    
    /**
     * Constructs an empty StringList with a specified initial capacity.
     *
     * @param initialSize the initial size of the internal array
     */
    public StringList(int initialSize)
    {
        numElements = 0;
        list = new String[initialSize];
    }
    
    /**
     * Adds an item to the end of the list, expanding the array if full.
     *
     * @param item the String to add to the list
     */
    public void add(String item)
    {
        // transfer list to a larger array when full
        if (numElements == list.length)
        {
            String[] tmp = new String[numElements + INITIAL_SIZE];

            for (int i = 0; i < numElements; i++)
            {
                tmp[i] = list[i];
            }

            list = tmp;
        }
        
        // add item
        list[numElements] = item;
        numElements++;
    }
    
    /**
     * Checks whether the list contains the specified item (case-insensitive).
     *
     * @param item the String to search for
     * @return true if the item is present in the list, false otherwise
     */
    public boolean contains(String item)
    {
        boolean found = false;

        for (int i = 0; (i < numElements) && !found; i++)
        {
            if (list[i].equalsIgnoreCase(item))
            {
                found = true;
            }           
        }

        return found;
    }
    
    /**
     * Retrieves the element at the given index.
     *
     * @param index the position of the element to retrieve
     * @return the String at the given index, or null if out of bounds
     */
    public String get(int index)
    {
        String result = null;

        if ((index >= 0) && (index < numElements))
        {
            result = list[index];
        }

        return result;
    }

    /**
     * Inserts the String item at position index, or appends it to the end
     * if index is greater than the current size of the list.
     *
     * @param index the position at which to insert the item
     * @param item the String to insert
     */
    public void insertAt(int index, String item)
    {
        // if index exceeds current size, append to the end
        if (index > numElements)
        {
            add(item);
        }
        else
        {
            // resize internal array if full
            if (numElements == list.length)
            {
                String[] tmp = new String[numElements + INITIAL_SIZE];

                for (int i = 0; i < numElements; i++)
                {
                    tmp[i] = list[i];
                }

                list = tmp;
            }

            // shift elements right to open slot at index
            for (int i = numElements; i > index; i--)
            {
                list[i] = list[i - 1];
            }

            // place item and update element count
            list[index] = item;
            numElements++;
        }
    }

    /**
     * Removes the first matching occurrence of item from the list.
     *
     * @param item the String to remove
     * @return true when item was successfully removed, false otherwise
     */
    public boolean remove(String item)
    {
        // search for matching element
        for (int i = 0; i < numElements; i++)
        {
            if (list[i].equalsIgnoreCase(item))
            {
                // shift remaining elements left to close the gap
                for (int j = i; j < numElements - 1; j++)
                {
                    list[j] = list[j + 1];
                }

                // clear trailing reference and decrement count
                list[numElements - 1] = null;
                numElements--;
                return true;
            }
        }

        return false;
    }

    /**
     * Returns the content of the list as an array of Strings without null entries.
     *
     * @return an array containing all non-null elements in the list
     */
    public String[] toArray()
    {
        String[] result = new String[numElements];

        // copy active elements into exact-sized array
        for (int i = 0; i < numElements; i++)
        {
            result[i] = list[i];
        }

        return result;
    }
}