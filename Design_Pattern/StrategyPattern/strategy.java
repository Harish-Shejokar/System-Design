

// file compression eg - .zip,  .rar,  .7z

interface CompressionStrategy {
    void compress();
}


class ZipCompression implements CompressionStrategy{
    public void compress() {
        System.out.println(".zip file logic");
    }
}

class RarCompression implements CompressionStrategy{
    public void compress() {
        System.out.println(".rar file logic");
    }
}

class SevenZipCompression implements CompressionStrategy{
    public void compress() {
        System.out.println(".7z file logic");
    }
}




class FileManager {
    private CompressionStrategy strategy;

    public FileManager(CompressionStrategy strategy) {
        this.strategy = strategy;
    }

    public void downloadFile(){
        strategy.compress();
    }

}




class MainMethod {
    public static void main(String[] args) {
        CompressionStrategy fileCompressionByRar = new RarCompression();
        FileManager fileManager = new FileManager(fileCompressionByRar);
        fileManager.downloadFile();
    }
}
