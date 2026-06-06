package com.ecommerce.data;

import com.ecommerce.utils.CsvUtils;
import com.ecommerce.utils.JsonUtils;
import org.testng.annotations.DataProvider;

import java.util.List;
import java.util.Map;

public final class TestDataProvider {
    private TestDataProvider() {
    }

    @DataProvider(name = "products", parallel = true)
    public static Object[][] products() {
        return toDataProvider(JsonUtils.readArray("products.json"));
    }

    @DataProvider(name = "users", parallel = true)
    public static Object[][] users() {
        return toDataProvider(JsonUtils.readArray("users.json"));
    }

    @DataProvider(name = "checkoutScenarios", parallel = true)
    public static Object[][] checkoutScenarios() {
        return toDataProvider(CsvUtils.read("checkout.csv"));
    }

    private static Object[][] toDataProvider(List<Map<String, String>> rows) {
        Object[][] data = new Object[rows.size()][1];
        for (int index = 0; index < rows.size(); index++) {
            data[index][0] = rows.get(index);
        }
        return data;
    }
}
