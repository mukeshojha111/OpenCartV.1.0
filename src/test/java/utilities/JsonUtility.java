package utilities;

import java.io.File;
import java.io.IOException;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;


public class JsonUtility {
	public String filePath;
	public ObjectMapper mapper;

    public JsonUtility(String filePath) {
        this.filePath = filePath;
        this.mapper = new ObjectMapper();
    }

    public String getValue(String key) throws IOException {

        JsonNode node = mapper.readTree(new File(filePath));

        return node.get(key).asString();
    }

    public int getIntValue(String key) throws IOException {

        JsonNode node = mapper.readTree(new File(filePath));

        return node.get(key).asInt();
    }
}
