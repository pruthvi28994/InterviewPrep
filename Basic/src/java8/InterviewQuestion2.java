package java8;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Stream;

public class InterviewQuestion2 {

	public static void main(String[] args) {
		var hashSet = new HashSet<Integer>();
		Map<Integer, String> hashMap = new HashMap<>();
	}

}

class demo {
	String name;
	
	String address;
	
	Integer Id;

	@Override
	public int hashCode() {
		return Objects.hash(Id, address, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		demo other = (demo) obj;
		return Objects.equals(Id, other.Id) && Objects.equals(address, other.address)
				&& Objects.equals(name, other.name);
	}
	
	
}
