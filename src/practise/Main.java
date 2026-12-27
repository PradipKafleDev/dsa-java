package practise;

import java.util.ArrayDeque;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(8);

        nodeAtLevelK(root, 2);
    }

   static void nodeAtLevelK(Node root, int level){
       ArrayList<Integer> result = new ArrayList<>();
       ArrayDeque<Pair> stack = new ArrayDeque<>();

       stack.push(new Pair(root, level));

       while (!stack.isEmpty()){
          Pair curr = stack.poll();
          if(curr.node == null) continue;
          if(curr.level == 0){
              result.add(curr.node.data);
              continue;
          }

          stack.push(new Pair(curr.node.right, curr.level - 1));
          stack.push(new Pair(curr.node.left, curr.level - 1));
       }
       System.out.println(result);

   }
}

class Pair {
    Node node;
    int level;
    public Pair(Node node, int level){
        this.node = node;
        this.level = level;
    }
}

class Node {
    int data;
    Node left;
    Node right;
    public Node(int data){
        this.data = data;
    }
}

