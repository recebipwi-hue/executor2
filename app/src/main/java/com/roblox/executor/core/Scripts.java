package com.neonx.executor.core;
import com.neonx.executor.model.Script;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
public final class Scripts {
    public static final Map<String,List<Script>> DB=new LinkedHashMap<>();
    static{
        add("universal",new Script("Infinite Yield","universal","Edge"),new Script("Rayfield UI","universal","Rayfield"),
            new Script("Hydroxide","universal","Hydra"),new Script("Dark Dex v4","universal","Moon"),
            new Script("Universal ESP","universal","Nexus"));
        add("blox fruits",new Script("BF Hub v4.2","blox fruits","Vega"),new Script("Fruit Sniper","blox fruits","Kyro"),
            new Script("Auto Farm Level","blox fruits","Vega"),new Script("Raid Helper","blox fruits","Nox"));
        add("pet sim 99",new Script("PS99 Auto Hatch","pet sim 99","HatchTeam"),new Script("Coin Farm","pet sim 99","Milo"));
        add("arsenal",new Script("Silent Aim","arsenal","Zephyr"),new Script("Player ESP","arsenal","Zephyr"));
        add("doors",new Script("Entity ESP","doors","Lumen"),new Script("Auto Skip","doors","Lumen"));
        add("grow a garden",new Script("Auto Plant","grow a garden","Seed"),new Script("Seed Sniper","grow a garden","Seed"));
        add("bedwars",new Script("Kill Aura","bedwars","Volt"),new Script("Bed ESP","bedwars","Volt"));
        add("steal a brainrot",new Script("Auto Steal","steal a brainrot","Rift"),new Script("Brainrot ESP","steal a brainrot","Rift"));
    }
    private static void add(String m,Script... l){List<Script>x=new ArrayList<>();for(Script s:l)x.add(s);DB.put(m,x);}
    public static List<Script> of(String m){List<Script>l=DB.get(m);return l==null?new ArrayList<Script>():l;}
}
