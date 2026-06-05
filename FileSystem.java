import FileSystemNodeComposite.Composite.File;
import FileSystemNodeComposite.Composite.Folder;
import FileSystemNodeComposite.FileSystemNode;
import SerachStrategy.SearchStrategy;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class FileSystem {
    private Folder root;
    private Folder currentDirectory;
    private static FileSystem instance;
    private FileSystem() {
        this.root = new Folder("/");
        this.currentDirectory = this.root;

    }
    public static FileSystem getInstance() {
        if (instance == null) {
            instance = new FileSystem();
        }
        return instance;
    }

    public Folder findParent(String path,boolean createMissingFolder){
        String components[] = path.split("/");
        Folder helper = root;
        for(String component : components) {
            if(component.isEmpty()) {
                continue;
            }
            if(!helper.hasChild(component)) {
                if(createMissingFolder) {
                    Folder currentFolder = new Folder(component);
                    helper.addChild(currentFolder);
                    currentFolder.setParent(helper);
                }
                else
                    return null;
            }

            helper = (Folder)helper.getChild(component);
        }
        return helper;
    }
    public void mkdir(String path) {
        Folder parent = findParent(path.substring(0,path.lastIndexOf('/')),true);
        String folderName = path.substring(path.lastIndexOf('/')+1);
        if(folderName.contains(".")) {
            throw new IllegalArgumentException("Invalid Folder name");
        }
        Folder child = new Folder(folderName);
        child.setParent(parent);
        parent.addChild(child);
    }

    public boolean addFile(String path,String content){
        Folder parent = findParent(path.substring(0,path.lastIndexOf('/')),true);
        String fileName = path.substring(path.lastIndexOf('/')+1);
        if(parent==null){
            throw new IllegalArgumentException("File Path is Invalid");
        }
        File node = (File)parent.getChild(fileName);
        int sizeDiff = 0;
        if(node==null){
            node = new File(fileName);
            node.setParent(parent);
            node.setContent(content);
            sizeDiff += node.getSize();
        }
        else{
            int prevSize = node.getSize();
            node.updateContent(content);
            int curSize = node.getSize();
            sizeDiff += prevSize - curSize;
        }
        parent.addChild(node);
        updateSize(node,sizeDiff);
        return true;
    }
    public void readFile(String path){
        Folder parent = findParent(path.substring(0,path.lastIndexOf('/')),true);
        String fileName = path.substring(path.lastIndexOf('/')+1);
        if(parent==null || parent.getChild(fileName) == null){
            throw new IllegalArgumentException("File Path is Invalid");
        }
        File node = (File)parent.getChild(fileName);
        System.out.println(node.getContent());

    }
    public void print(){
        root.print(0);
    }
    public void cd(String folderName){
        if(currentDirectory.hasChild(folderName)){
            currentDirectory = (Folder)currentDirectory.getChild(folderName);
        }
        else{
            throw new IllegalArgumentException("Folder does not exist");
        }
    }
    public void cdBack(){
        if(currentDirectory==root){
            throw new IllegalArgumentException("Already at Root directory");
        }
        currentDirectory = (Folder)currentDirectory.getParent();
    }
    public void pwd(){
        Folder helper = currentDirectory;
        StringBuilder content = new StringBuilder();
        List<String> path = new ArrayList<>();
        while(helper.getParent()!=null){
            path.add(helper.getName());
            helper = (Folder) helper.getParent();
        }
        path.reversed();
        content.append("/");
        for(int i=path.size()-1;i>=0;i--){
            content.append(path.get(i));
            content.append("/");
        }
        System.out.println(content);
    }
    private void updateSize(File node, int sizeDiff) {
        Folder parent = (Folder)node.getParent();
        while(parent!=null){
            parent.setSize(parent.getSize() + sizeDiff);
            parent = (Folder)parent.getParent();
        }
    }
    public void filter(Map<String,Object> params, SearchStrategy searchStrategy){
        List<FileSystemNode> result = searchStrategy.search(root,params);
        if(result==null){
            System.out.println("No file found");
        }
        else{
            System.out.println(result.size()+" Files found!!");
            for(FileSystemNode node : result){
                System.out.println(node.getName());
            }
        }

    }
}
