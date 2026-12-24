package com.neonx.executor.ui;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.neonx.executor.R;
import com.neonx.executor.model.Script;
import java.util.ArrayList;
import java.util.List;
public class ScriptAdapter extends RecyclerView.Adapter<ScriptAdapter.VH> {
    private final List<Script> items=new ArrayList<>();private int selected=-1;
    public void set(List<Script> l){items.clear();items.addAll(l);selected=items.isEmpty()?-1:0;notifyDataSetChanged();}
    public void select(int p){if(p<0||p>=items.size())return;int o=selected;selected=p;notifyItemChanged(o);notifyItemChanged(selected);}
    public int selectedIndex(){return selected;}
    public Script selectedItem(){return selected<0||selected>=items.size()?null:items.get(selected);}
    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup p,int t){
        return new VH(LayoutInflater.from(p.getContext()).inflate(R.layout.item_script,p,false));}
    @Override public void onBindViewHolder(@NonNull VH h,int pos){
        Script s=items.get(pos);h.name.setText(s.name);h.map.setText(s.map+" · "+s.author);
        boolean on=pos==selected;h.sel.setText(on?"ATIVO":"USAR");h.sel.setSelected(on);
        h.itemView.setOnClickListener(v->{int o=selected;selected=h.getBindingAdapterPosition();
            notifyItemChanged(o);notifyItemChanged(selected);});}
    @Override public int getItemCount(){return items.size();}
    static class VH extends RecyclerView.ViewHolder{
        TextView name,map,sel;
        VH(@NonNull View v){super(v);name=v.findViewById(R.id.tvName);map=v.findViewById(R.id.tvMap);sel=v.findViewById(R.id.tvSel);}}
}
