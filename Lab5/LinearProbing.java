// Le Hong Phuc
// Favourite football team: Barca
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
public class LinearProbing<K,V> extends UR_HashTable<K,V>{
    public Integer[] state;
    public LinearProbing(){
        super();
    }
    public LinearProbing(int capacity) {
        super(capacity);
        state = new Integer[m];
        for(int i=0;i<m;i++) state[i]=0;
    }
    private int hashString(String stringValue) {
        int hashCode = 0;
        for (int i = 0; i < stringValue.length(); i++) {
            hashCode += stringValue.charAt(i);
        }
        return hashCode;
    }
    private int hashInt(int intValue) {
        return intValue & 0x7FFFFFFF;
    }
    // return hash value
    private int hash(K o){
        int h;
        if(o instanceof String){
            h = hashString((String) o);
        }
        else if(o instanceof Integer){
            h = hashInt((Integer)o);
        }
        else {
            throw new IllegalArgumentException("Unsupported key type: " + o.getClass());
        }
        return h % m;
    }
    // resize the map and add all the elements in again
    private void resize(int capacity){
        K[] keys2 = Arrays.copyOf(keys, m);
        V[] vals2 = Arrays.copyOf(vals, m);
        int m1 = m;
        m = capacity;
        keys = (K[]) new Object[m];
        vals = (V[]) new Object[m];
        state = new Integer[m];
        for(int i=0;i<m;i++) state[i]=0;
        for(int i=0;i<m1;i++){
            put(keys2[i], vals2[i]);
        }
    }
    @Override
    public void put(K k, V v){
        int ini = hash(k);
        boolean findEmptySinceStart = false;
        for(int i=0; !findEmptySinceStart && i <m;i++){
            int ind = (ini+i)%m;
            if(state[ind] == 0){
                findEmptySinceStart = true;
            }
            else if(state[ind]==2){
                if(k.equals(keys[ind])){
                    vals[ind] = v;
                    System.out.println("Modify key "+k+" to value "+v+" at bucket "+ind);
                    return;
                }
            }
        }
        for(int i=0;i<m;i++){
            int ind = (ini+i)%m;
            if(state[ind] != 2){
                keys[ind]=k;
                vals[ind]=v;
                state[ind] = 2;
                System.out.println("Add key "+k+" with value "+v+" at bucket "+ind);
                inserts++;
                return;
            }
            else collisions++;
        }
    }
    @Override
    public V get(K k){
        int ini = hash(k);
        int ind;
        for(int i=0;i<m;i++){
            ind = (ini+i)%m;
            if(state[ind] == 0){
                System.out.println("Do not have key for get "+k);
                return null; // Error
            }
            if(state[ind] == 2){
                if(k.equals(keys[ind])){
                    return vals[ind];
                }
            }
        }
        System.out.println("Do not have key for get "+k);
        return null; // Error
    }
    @Override
    public void delete(K k){
        int ini = hash(k);
        int ind = 0;
        for(int i=0;i<m;i++){
            ind = (ini+i)%m;
            if(state[ind] == 0){
                System.out.println("Do not have key for delete "+k);
                return; // Error
            }
            if(state[ind] == 2){
                if(k.equals(keys[ind])){
                    state[ind] = 1;
                    System.out.println("Delete key "+k+" with value "+vals[ind]+" at bucket "+ind);
                    return;
                }
            }
        }
    }
    @Override
    public int size(){
        int ans=0;
        for(int i=0;i<m;i++){
            if(state[i]==2) ans++;
        }
        return ans;
    }
    @Override
    public boolean isEmpty(){
        return !(size() > 0);
    }
    @Override
    public boolean contains(K k){
        int ini = hash(k);
        for(int i=0;i <m;i++){
            int ind = (ini+i)%m;
            if(state[ind] == 0){
                return false;
            }
            else if(state[ind]==2){
                if(k.equals(keys[ind])) return true;
            }
        }
        return false;
    }
    @Override
    public Iterable<K> keys(){
        return () -> new Iterator<K>() {
            int ind = 0;
            @Override
            public boolean hasNext() {
                while (ind < m && state[ind] == 0) {
                    ind++;
                }
                return ind < m;
            }
            @Override
            public K next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return keys[ind++];
            }
            @Override
            public void remove() {
                throw new UnsupportedOperationException();
            }
        };
    }
    
}