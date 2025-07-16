public class UserLinkedList implements WalkThroughUserLinkedListInterface {
    private UserNode headNode;
    public void UserLinkedLink() { //constructor
        this.headNode = null; //initialize head node to be null.
    }

    @Override
    public boolean addUserNode(String name) { //start of addUserNode method.
        if (headNode == null) { //if the head node is null, then set the new node as the same as head.
            headNode = new UserNode(name);
            return true; //function complete
        }
        UserNode current = headNode; //Go through the list to check for duplicates and find the last node.
        while (current != null) { //end of while loop.
            if (current.getName().equals(name)) {
                return false; //we have found a duplicate, function incomplete.
            }
            if (current.getNextNode() == null) { //start of if statement.
                // Reached the end, add new node
                current.setNextNode(new UserNode(name));
                return true; //function complete.
            } //end of if statement.
            current = current.getNextNode();
        } //end of while loop.

        return false; //function complete.
    } //end of addUserNode method.

    @Override
    public void printUserList() { //start of printUserLink method.
        if (headNode == null) { //start of if statement.
            System.out.println("List is null!");
            return;
        } //end of if statement.
        UserNode current = headNode;
        while (current != null) { //start of while loop.
            System.out.println(current.getName());
            current = current.getNextNode();
        } //end of while loop.
    } //end of printUserLink method.

    @Override
    public boolean insertUserNode(String name) { //start of insertUserNode method.
        UserNode newNode = new UserNode(name);

        // If the list is empty, the new node becomes the now head of the list.
        if (headNode == null) { //start of if statement.
            headNode = newNode; //newNode becomes head node.
            return true; //function complete.
        } //end of if statement.

        // Check if the new node should be inserted at the beginning of the linked list.
        if (name.compareTo(headNode.getName()) < 0) { //start of if statement.
            newNode.setNextNode(headNode); //sets new node to the beginning of the linked list.
            headNode = newNode;
            return true; //function complete.
        } //end of if statement.

        // Go through the list to find the correct alphabetical order the new node should go in.
        UserNode current = headNode;
        while (current.getNextNode() != null && name.compareTo(current.getNextNode().getName()) > 0) { //start of while
            current = current.getNextNode();
        } //end of while

        // Check for possible duplicates
        if (current.getNextNode() != null && current.getNextNode().getName().equals(name)) { //start of if
            return false; // The given name already exists & function incomplete.
        } //end of if
        // Insert the new node in the correct position
        newNode.setNextNode(current.getNextNode());
        current.setNextNode(newNode);
        return true; //function complete.
    } //end of insertUserNode method.

    // Deletes a UserNode by name
    @Override
    public boolean deleteUserNode(String name) { //start of deleteUserNode method.
        if (headNode == null) { //start of if statement.
            return false; // List is empty and function incomplete.
        } //end of if statement.

        // Check if the head node is the one that needs to be deleted.
        if (headNode.getName().equals(name)) { //start of if statement.
            headNode = headNode.getNextNode();
            return true; //function complete.
        } //end of if statement.

        UserNode current = headNode; //go through the list to find node to delete.
        while (current.getNextNode() != null && !current.getNextNode().getName().equals(name)) { //start of while loop
            current = current.getNextNode();
        } //end of while loop.

        if (current.getNextNode() == null) { //start of if statement.
            return false; // Node to delete not found.
        } //end of if statement.
        current.setNextNode(current.getNextNode().getNextNode()); //removes the node from the list.
        return true; //functino complete.
    } //end of deleteUserNode method.
} //end of UserLinkedList class.
