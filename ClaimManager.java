
package com.towny.mod.claim;

import com.towny.mod.data.*;

import java.util.HashMap;
import java.util.Map;

public class ClaimManager {

    private final Map<String,String> claimed = new HashMap<>();
    private final TownManager townManager;

    public ClaimManager(TownManager tm){
        this.townManager = tm;
    }

    public boolean isClaimed(String c){
        return claimed.containsKey(c);
    }

    public boolean claim(String town, String chunk){

        if(claimed.containsKey(chunk)) return false;

        Town t = townManager.getTown(town);
        if(t == null) return false;

        claimed.put(chunk, town);
        t.addChunk(chunk);

        return true;
    }
}
