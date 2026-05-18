package common;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Comparator;
import java.util.List;
import java.util.Properties;
import java.util.function.Function;
import java.util.stream.Collectors;

import model.Paginated;

public class Util {
	
	private final static Integer PAGE_SIZE = 5;
	
	public static String getPropMessage(ErrorCode errorCode) {
		Properties props = new Properties();
		String message=null;
		ClassLoader classloader = Thread.currentThread().getContextClassLoader();
		try (InputStream is = classloader
		        .getResourceAsStream("messages_ja.properties")) { 
		    props.load(new InputStreamReader(is, StandardCharsets.UTF_8));
			message = props.getProperty(String.valueOf(errorCode));
		}catch(Exception e) {
			throw new RuntimeException();
		}
		return message;
	}
	
	public static <T> Paginated<T> pagenation(List<T>list,String page){
		Paginated<T> pages = new Paginated<T>();
		int pageNum = 1;
	    if (page != null && !page.isEmpty()) {
	        pageNum = Integer.parseInt(page);
	    }
	    pages.setPageNum(pageNum);
	    int totalItems = list.size();
	    int startIndex = (pageNum - 1) * PAGE_SIZE;
	    int endIndex = Math.min(startIndex + PAGE_SIZE, totalItems);
	    list = list.subList(startIndex, endIndex);

	    int totalPages = (int) Math.ceil((double) totalItems / PAGE_SIZE);
	    pages.setTotalPages(totalPages);
	    pages.setList(list);
		return pages;
	}

	/**
	 * ソート
	 * @param <T>
	 * @param list
	 * @param comparator
	 * @return
	 */
	public static <T> List<T> sort(List<T>list,Comparator<? super T> comparator) {
		return list.stream().sorted(comparator).collect(Collectors.toList());
	}
	/**
	 * フィルター
	 * @param <T>
	 * @param <R>
	 * @param list
	 * @param filter
	 * @param f
	 * @return
	 */
	public static <T, R> List<T> filter(List<T>list,String filter,Function<T,R> f){
		return (List<T>) list.stream().filter(item->f.apply(item).equals(filter)).collect(Collectors.toList());
	}
	/**
	 * サーチ(filterの際スペース削除、入力値ともに英字は大文字統一で検索、部分一致でok)
	 * @param <T>
	 * @param <R>
	 * @param list
	 * @param searchValue
	 * @param f
	 * @return
	 */
	public static <T,R> List<T> search(List<T>list,String searchValue,Function<T,String> f){
		return list.stream()
				.filter(wed->f.apply(wed).replaceAll(" ","").toUpperCase().contains(searchValue))
				.collect(Collectors.toList());
	}
}
