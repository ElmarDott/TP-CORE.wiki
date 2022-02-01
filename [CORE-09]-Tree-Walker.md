# TreeWalker

@**since**: 1.0 > @**api-version**: 2.0 > **Dependencies**: none

Files:

- **API Interface** org.europa.together.business.[TreeWalker](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/business/TreeWalker.java)
- **Domain Object** org.europa.together.domain.[TreeNode](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/domain/TreeNode.java)
- **Implementation** org.europa.together.application.[ListTree](https://github.com/ElmarDott/TP-CORE/blob/master/src/main/java/org/europa/together/application/ListTree.java)

---

The TreeWalker is a simple implementation of a tree data structure. As usage is suggested to store and display directory hierarchies or equal puropses. The internal reference is a simple List of TreeNodes. This approach is not designed for large structures. Because of this limitation the performance will slow down as bigger the tree grows.

**basic theory**

![](https://github.com/ElmarDott/TP-CORE/wiki/images/Tree.jpg)



