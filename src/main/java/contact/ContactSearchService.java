package contact;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.ImportResource;

public class ContactSearchService {
//	@Resource
	@Autowired
	@Qualifier("usedDao")
	private ContactDao contactDao;
	
	public ContactSearchService() {
		System.out.println("검색 자동생성자");
	}
	
//	@Autowired
	public ContactSearchService(ContactDao contactDao) {
		System.out.println("contactDao:"+ contactDao);
		this.contactDao = contactDao;
	}

	public ContactSet searchContact(String name) {
		if (verify(name)) {
			return contactDao.select(name);
			
		}else {
			System.out.println("찾을수가 없어요");
		}return null;
		
		
	}
	
	public boolean verify(String name) {
		ContactSet contactSet = contactDao.select(name);
		return contactSet != null ? true:false;
	}
	
//	@Autowired
//	public void setContactDao(ContactDao contactDao) {
//		this.contactDao = contactDao;
//	}

}
