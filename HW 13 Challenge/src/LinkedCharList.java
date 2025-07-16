/**
 * HW-13 -- LinkedCharList.java
 * <p>
 * Creates a Linked List
 *
 * @author Aneeshkrishna Parthasarathy, L04
 * @version November 17, 2024
 */
public class LinkedCharList implements LinkedCharListInterface { //start of LinkedCharList class.
    private CharNode headNode;

    public LinkedCharList() { //constructor
        this.headNode = null; //initializes headNode to be null on default.
    }

    @Override
    public void constructCharList(char[] listChars) { //start of constructCharList method.
        this.headNode = null; //initializes head node to be null.
        CharNode temporaryCurrentNode = null; //creates temporary node to store node values.

        for (char characters : listChars) { //for loop traverses through listChars
            CharNode temporaryNode = new CharNode(characters); //initializes a temporary node.
            if (this.headNode == null) {
                this.headNode = temporaryNode; //if head node is non-existent, assign temporary node to it.
                temporaryCurrentNode = headNode; //headNode is the node we just worked on.
            } else { //if head node is already present.
                temporaryCurrentNode.setNextNode(temporaryNode); //assign temporary node to the node after current node.
                temporaryCurrentNode = temporaryNode;
                //current node is moved to temporary node since we just worked on it.
            } //end of else statement.
        } //end of for loop.
    } //end of constructCharList method.

    @Override
    public void addChar(char c) { //start of addChar method.
        CharNode temporaryNewNode = new CharNode(c);
        if (headNode == null) { //if headNode is empty.
            headNode = temporaryNewNode; //assign newNode to headNode.
            return; //end method.
        } //end of if.
        CharNode temporaryCurrentNode = headNode; //creates temporary current node.
        while (temporaryCurrentNode.getNextNode() != null) { //as long as there is a next node
            temporaryCurrentNode = temporaryCurrentNode.getNextNode(); //moves temporaryCurrentNode to next node.
        } //end while.
        temporaryCurrentNode.setNextNode(temporaryNewNode);
        //sets the next node in temporaryCurrentNode equal to the new node.
    } //end of addChar method.

    @Override
    public void insertCharAt(char c, int index) { //start of insertCharAt method.
        CharNode temporaryNewNode = new CharNode(c); //temporary newNode
        if (index <= 0 || headNode == null) { //if head node is empty.
            temporaryNewNode.setNextNode(headNode); //sets head node to char c.
            headNode = temporaryNewNode; //sets headNode to the new node.
            return; //ends method.
        }
        CharNode temporaryCurrentValue = headNode; //temp value.
        int nodeCounter = 0; //initialize counter.
        while ((temporaryCurrentValue.getNextNode() != null) && (nodeCounter < index - 1)) {
            //while there is a next node and the counter is less than index - 1 (total values)
            temporaryCurrentValue = temporaryCurrentValue.getNextNode(); //sets tcv to equal to next node.
            nodeCounter++; //increment counter.
        } //end of while.
        temporaryNewNode.setNextNode(temporaryCurrentValue.getNextNode()); //sets  tcv equal to next node.
        temporaryCurrentValue.setNextNode(temporaryNewNode); //moves tcv one step ahead.
    } //end of insertCharAt method.

    @Override
    public char getCharAt(int index) throws IndexOutOfBoundsException { //start of getCharAt method.
        CharNode temporaryCurrentNode = headNode;
        int temporaryNodeCounter = 0; //initialize counter.
        while (temporaryCurrentNode != null) { //while tcn exists.
            if (temporaryNodeCounter == index) { //if tnc is equal to specified index in parameter.
                return temporaryCurrentNode.getC(); //returns the value in tcn (character at specified index).
            } //end if.
            temporaryCurrentNode = temporaryCurrentNode.getNextNode(); //sets tcn equal to next node.
            temporaryNodeCounter++; //increment counter.
        } //end while.
        throw new IndexOutOfBoundsException(String.format("Index %d out of bounds for length %d",
                index, temporaryNodeCounter));
        //handles IOB exception in the said manner.
    } //end of getCharAt method.

    private LinkedCharList[] addToArray(LinkedCharList[] lists, LinkedCharList list) { //start of addToArray.
        LinkedCharList[] resultingArray = new LinkedCharList[lists.length + 1]; //initialize RA
        //used outside resource for aid
        System.arraycopy(lists, 0, resultingArray, 0, lists.length);
        //researched google to find and understand array copy method.
        resultingArray[lists.length] = list;
        return resultingArray; //return RA & end method.
    } //end of addToArray method.

    public LinkedCharList[] splitLinkedCharList(char regex) { //start splitLinkedCharList method.
        if (this.headNode == null) { //if head node is empty.
            return new LinkedCharList[0];
        } //end if
        LinkedCharList[] resultingArray = new LinkedCharList[0]; //empty array.
        LinkedCharList currentCharList = new LinkedCharList(); //initialize CCL
        CharNode currentCharNode = this.headNode; //initialize CCN

        while (currentCharNode != null) { //as long as CCN isn't empty
            if (currentCharNode.getC() == regex) { //if the node placement is same as the regex value.
                resultingArray = addToArray(resultingArray, currentCharList); //calls custom addToArray method.
                currentCharList = new LinkedCharList();
            } else { //end if & start else.
                currentCharList.addChar(currentCharNode.getC());
            } //end else.
            currentCharNode = currentCharNode.getNextNode();
        } //end while loop
        resultingArray = addToArray(resultingArray, currentCharList);

        return resultingArray; //returns the resulting array and ends method.
    } //end splitLinkedCharList method.
} //end of LinkedCharList class.