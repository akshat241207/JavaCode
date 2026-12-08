class Node{
       int data;
       Node left,right;

       public Node(int key){
           data = key;
           left = null;
           right = null;
       }
}

    class BinaryTree{
        static Node root;

        BinaryTree() {
            root = null;
        }

        void preorder(Node root){
            if(root == null){
                return;
            }

            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }

        void inorder(Node root){
            if(root == null){
                return;
            }

            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }

        void postorder(Node root){
            if(root == null){
                return;
            }
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }

        int numNodes(Node root){
            if(root == null){
                return 0;
            }
            return 1 + numNodes(root.left) + numNodes(root.right);
        }

        int noOfleafNode(Node root){
            if(root == null){
                return 0;
            }
            if(root.left == null && root.right == null){
                return 1;
            }
            return noOfleafNode(root.left) + noOfleafNode(root.right);
        }

        int noOfNonleafNode(Node root){
            if(root == null){
                return 0;
            }
            if(root.left == null && root.right == null){
                return 0;
            }
            return 1 + noOfNonleafNode(root.left) + noOfNonleafNode(root.right);
        }

        int fullNode(Node root){
            int num = 1;
            if(root == null){
                return 0;
            }
            if(root.left == null || root.right == null){
                num = 0;
            }
            return num + fullNode(root.left) + fullNode(root.right);
        }

        public static void main(String[] args) {
            BinaryTree tree = new BinaryTree();
            tree.root = new Node(1);
            tree.root.left = new Node(2);
            tree.root.right = new Node(3);
            tree.root.left.left = new Node(4);
            tree.root.left.right = new Node(5);
            tree.root.right.left = new Node(6);
            tree.root.right.right = new Node(7);

            System.out.print("Preorder : ");
            tree.preorder(root);
            System.out.println();


            System.out.print("Inorder : ");
            tree.inorder(root);
            System.out.println();


            System.out.print("Postorder : ");
            tree.postorder(root);
            System.out.println();

            System.out.print("The Number of Nodes are : ");
            int count = tree.numNodes(root);
            System.out.println(count);


            System.out.print("The Number of leaf Nodes are : ");
            int leaf = tree.noOfleafNode(root);
            System.out.println(leaf);

            System.out.print("The Number of Non leaf Nodes are : ");
            int Nonleaf = tree.noOfNonleafNode(root);
            System.out.println(Nonleaf);

            System.out.print("The Number of Full nodes are : ");
            int FullNode = tree.fullNode(root);
            System.out.println(FullNode);


        }
}



