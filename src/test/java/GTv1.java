package ee.ut.math.tvt.salessystem.dao;

import org.junit.Test;
import static org.junit.Assert.*;
import ee.ut.math.tvt.salessystem.dataobjects.SoldItem;
import ee.ut.math.tvt.salessystem.dataobjects.StockItem;
import java.util.List;

public class GTv1 {

	@Test(timeout = 4000)
	public void testFindStockItemWithZero() throws Throwable {
	    InMemorySalesSystemDAO inMemorySalesSystemDAO0 = new InMemorySalesSystemDAO();
	    StockItem stockItem0 = inMemorySalesSystemDAO0.findStockItem(0L);
	    assertNull(stockItem0);
	}

	@Test(timeout = 4000)
	public void testBeginTransaction() throws Throwable {
	    InMemorySalesSystemDAO inMemorySalesSystemDAO0 = new InMemorySalesSystemDAO();
	    StockItem stockItem0 = new StockItem();
	    SoldItem soldItem0 = new SoldItem(stockItem0, (-1326));
	    inMemorySalesSystemDAO0.saveSoldItem(soldItem0);
	    StockItem stockItem1 = new StockItem();
	    inMemorySalesSystemDAO0.saveStockItem(stockItem1);
	    inMemorySalesSystemDAO0.beginTransaction();
	}

	@Test(timeout = 4000)
	public void testRollbackTransaction() throws Throwable {
	    InMemorySalesSystemDAO inMemorySalesSystemDAO0 = new InMemorySalesSystemDAO();
	    SoldItem soldItem0 = new SoldItem();
	    inMemorySalesSystemDAO0.saveSoldItem(soldItem0);
	    inMemorySalesSystemDAO0.findStockItems();
	    inMemorySalesSystemDAO0.saveSoldItem(soldItem0);
	    inMemorySalesSystemDAO0.rollbackTransaction();
	}

	@Test(timeout = 4000)
	public void testCommitTransaction() throws Throwable {
	    InMemorySalesSystemDAO inMemorySalesSystemDAO0 = new InMemorySalesSystemDAO();
	    inMemorySalesSystemDAO0.beginTransaction();
	    StockItem stockItem0 = new StockItem();
	    SoldItem soldItem0 = new SoldItem(stockItem0, 2212);
	    inMemorySalesSystemDAO0.saveStockItem(stockItem0);
	    inMemorySalesSystemDAO0.saveSoldItem(soldItem0);
	    inMemorySalesSystemDAO0.commitTransaction();
	    List<StockItem> list0 = inMemorySalesSystemDAO0.findStockItems();
	    assertFalse(list0.isEmpty());
	}

	@Test(timeout = 4000)
	public void testFindStockItemReturningStockItemWhereGetPriceIsPositive() throws Throwable {
	    InMemorySalesSystemDAO inMemorySalesSystemDAO0 = new InMemorySalesSystemDAO();
	    inMemorySalesSystemDAO0.findStockItem(1575L);
	    inMemorySalesSystemDAO0.saveStockItem((StockItem) null);
	    inMemorySalesSystemDAO0.findStockItem(3L);
	    // Undeclared exception!
	    inMemorySalesSystemDAO0.findStockItem((-1075L));
	}

	@Test(timeout = 4000)
	public void testFindStockItems() throws Throwable {
	    InMemorySalesSystemDAO inMemorySalesSystemDAO0 = new InMemorySalesSystemDAO();
	    List<StockItem> list0 = inMemorySalesSystemDAO0.findStockItems();
	    assertFalse(list0.isEmpty());
	}

}