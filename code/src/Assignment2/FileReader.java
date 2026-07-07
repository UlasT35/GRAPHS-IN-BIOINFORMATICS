package Assignment2;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
public class FileReader {
	private String infoFile="9606.protein.info.v12.0.txt";
	private String linkFile="9606.protein.links.v12.0.txt";
	Protein p;
	private  Map<String, Protein> proteinTable = new HashMap<>();
	Graph<Protein> g=new Graph<>();
	public FileReader(Graph<Protein> graph) {
		this.g=graph;
	}
	void readInfoFile() {
		try (BufferedReader br = new BufferedReader(
				new InputStreamReader(new FileInputStream(infoFile), StandardCharsets.UTF_8))) {
			// başlığı al ve geç
			br.readLine();
			// her satırı sırayla oku indekslerle yerleştir
			String line;
			while ((line = br.readLine()) != null) {
				//boşluklara göre ayırıyor
				String[] f = line.split("\\s+");
				// annotation birden fazla kelime içeriyor bu yüzden tek şekilde alamıyoruz
	            StringBuilder sb = new StringBuilder();
	            for (int i = 3; i < f.length; i++) {
	                sb.append(f[i]).append(" ");
	            }
	            String annotation = sb.toString().trim();
				p=new Protein(f[0],f[1],Integer.parseInt(f[2]),annotation);
				proteinTable.put(p.getId(), p);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	void LoadGraph(int num) {
		readInfoFile();
		try (BufferedReader br = new BufferedReader(
				new InputStreamReader(new FileInputStream(linkFile), StandardCharsets.UTF_8))) {
			// başlığı al ve geç
			br.readLine();
			// her satırı sırayla oku indekslerle yerleştir
			String line;
			while ((line = br.readLine()) != null) {
				//boşluklara göre ayırıyor
				String[] f = line.split("\\s+");
				if(Integer.parseInt(f[2])>=num) {
					Protein p1 = proteinTable.get(f[0]);
	                Protein p2 = proteinTable.get(f[1]);
	                if (p1 != null && p2 != null) {
	                	g.addVertex(p1);
						g.addVertex(p2);
						g.addEdge(p1, p2, Integer.parseInt(f[2]));
	                }	
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
}
