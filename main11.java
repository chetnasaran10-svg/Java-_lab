class Node{
    String url;
    Node next;
    Node prev;
}
class BrowserHistory {
Node curr;
    public BrowserHistory(String homepage) {
        curr = new Node();
        curr.url = homepage;
        curr.next = null; curr.prev = null;    
    }
    
    public void visit(String url) {
        Node newNode = new Node();
        newNode.url = url;
        curr.next = newNode;
        newNode.prev = curr;
        newNode.next = null;
        curr = newNode;

    }
    
    public String back(int steps) {
        while(steps>0 && curr.prev!=null){
            curr = curr.prev; steps--;
        }
        return curr.url;
    }
    
    public String forward(int steps) {
        while(steps>0 && curr.next!=null){
            curr = curr.next;steps--;
        }
        return curr.url;
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */

