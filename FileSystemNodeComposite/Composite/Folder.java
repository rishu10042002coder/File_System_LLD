package FileSystemNodeComposite.Composite;

import FileSystemNodeComposite.FileSystemNode;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Data
@Getter
@Setter
public class Folder extends FileSystemNode {
    private HashMap<String,FileSystemNode> children;
    public Folder(String name) {
        super(name);
        children = new HashMap<>();
    }
    public void addChild(FileSystemNode child) {
        children.put(child.getName(),child);
    }
    public void removeChild(FileSystemNode child) {
        children.remove(child);
    }
    public void print(int depth) {
        String indent = " ".repeat(depth*2+1);
        System.out.println(indent+name);
        for (FileSystemNode child : children.values()) {
            child.print(depth+1);
        }
    }
    public boolean hasChild(String child){
        return children.containsKey(child);
    }
    public void updateSize(int diff){
        this.size += diff;
    }
    public FileSystemNode getChild(String childName){
        return children.get(childName);
    }
}
