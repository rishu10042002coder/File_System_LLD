package FilterChain;

import FileSystemNodeComposite.FileSystemNode;

import java.util.Map;

public interface Filter {
    boolean filter(FileSystemNode node, Map<String,Object> params);
}
