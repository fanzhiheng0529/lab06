package it.unibo.generics.graph.impl;

import it.unibo.generics.graph.api.Graph;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class GraphImpl<N> implements Graph<N>{
    private final Map<N, Set<N>> edges = new HashMap<>();

    @Override
    public void addNode(final N node) {
        if(node != null){
            this.edges.putIfAbsent(node, new HashSet<>());
        }
    }

    @Override
    public void addEdge(N source, N target) {
        if(source != null && target != null){
            this.addNode(source);
            this.addNode(target);
            this.edges.get(source).add(target);
        }
    }

    @Override
    public Set<N> nodeSet() {
        return new HashSet<>(this.edges.keySet());
    }

    @Override
    public Set<N> linkedNodes(N node) {
        final Set<N> links = this.edges.get(node);
        if(links != null){
            return new HashSet<>(links);
        }
        else{
            return Collections.emptySet();
        }
    }

    @Override
    public List<N> getPath(N source, N target) {
        if(!this.edges.containsKey(target) || !this.edges.containsKey(source)){
            return Collections.emptyList();
        }

        final Queue<N> queue = new LinkedList<>();
        final HashMap<N, N> parentMap = new HashMap<>();

        queue.add(source);
        parentMap.put(source,null);

        while(!queue.isEmpty()){
            final N current = queue.poll();

            if(current.equals(target)){
                break;
            }


            for(final N neighbor : this.linkedNodes(current)){
                if(!parentMap.containsKey(neighbor)){
                    parentMap.put(neighbor, current);
                    queue.add(neighbor);
                }
            }
        }
        if(!parentMap.containsKey(target)){
                return Collections.emptyList();
            }

        final List<N> path = new LinkedList<>();
        N current = target;

        while(current != null){
            path.add(0 ,current);
            current = parentMap.get(current);
        }

        return path;
    }

}
