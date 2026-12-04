package contact;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class ContactRegisterService {
	@Autowired
	@Qualifier("usedDao")
	private ContactDao contactDao;
	
	public ContactRegisterService() {
		System.out.println("레지스트 자동생성자");
	}

//	@Autowired 
	public ContactRegisterService(ContactDao contactDao) {
		System.out.println("contactDao:"+ contactDao);
		this.contactDao = contactDao;
	}
	
	public void register(ContactSet contactSet) {
		String name = contactSet.getName();
		if (verfy(name)) {
			contactDao.insert(contactSet);
			
		}else {
			System.out.println("이미 있는 이름이에요");
		}
		
	}
	
	public boolean verfy(String name) {
		ContactSet contactSet = contactDao.select(name);
		return contactSet == null ? true : false;
	}

//	@Autowired
//	public void setContactDao(ContactDao contactDao) {
//		this.contactDao = contactDao;
//	}
	
}
