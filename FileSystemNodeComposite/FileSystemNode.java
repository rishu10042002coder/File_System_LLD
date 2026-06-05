package FileSystemNodeComposite;


import lombok.Data;

@Data
public abstract class FileSystemNode {
    protected int size;
    protected FileSystemNode parent;
    protected String name;
    public FileSystemNode(String name) {
        this.size = 0;
        this.parent = null;
        this.name = name;
    }
    public abstract void print(int depth);

}
