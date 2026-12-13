package Tree;
import java.util.*;
public class populateNextRightPointer {
    public Node connect(Node root) {
        if(root==null){
            return root;
        }
        Queue<Node> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            int size = q.size();
            for(int i=0; i< size; i++){
                Node curr= q.poll();
                if(curr.left!=null){
                    q.offer(curr.left);
                }if(curr.right!= null){
                    q.offer(curr.right);
                }
                if(i<size-1){
                    curr.next=q.peek();
                }else{
                    curr.next=null;
                }
            }

        }
        return root;
    }
}
