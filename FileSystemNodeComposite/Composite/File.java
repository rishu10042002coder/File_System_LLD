package FileSystemNodeComposite.Composite;

import FileSystemNodeComposite.FileSystemNode;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;


@Data
@Getter
@Setter
public class File extends FileSystemNode {
    private String content;
    public File(String name) {
        super(name);
    }
    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
        this.size += content.length();
    }
    public void updateContent(String content) {
        this.content = content;
        this.size = content.length();
    }
    public void print(int depth) {
        String indent = " ".repeat(depth*2);
        System.out.println(indent + name);
    }
}
