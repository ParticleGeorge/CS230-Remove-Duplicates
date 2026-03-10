public boolean removeDuplicates()
{
    checkIntegrity();
    boolean success = false;

    System.out.println("The items currently in the bag are: ");
    System.out.println(this.toString());

    if (isEmpty())
    {
        return true;
    }

    for (int i = 0; i < numberOfEntries; i++)
    {
        T currentItem = bag[i];

        for (int j = i + 1; j < numberOfEntries; j++)
        {
            if (bag[j].equals(currentItem))
            {
                removeEntry(j);
                j--; // stay at same position because items shifted left
                success = true;
            }
        }
    }

    System.out.println("The items in the bag are now: ");
    System.out.println(this.toString());

    return success;
}