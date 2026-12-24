/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class LogAnalysisProductCategory extends AbstractModel {

    /**
    * 产品名
    */
    @SerializedName("Product")
    @Expose
    private String Product;

    /**
    * 产品名
    */
    @SerializedName("ProductName")
    @Expose
    private String ProductName;

    /**
    * 产品分类
    */
    @SerializedName("LogCategory")
    @Expose
    private String LogCategory;

    /**
    * 产品分类名称
    */
    @SerializedName("LogCategoryName")
    @Expose
    private String LogCategoryName;

    /**
    * 产品子分类
    */
    @SerializedName("LogSubCategory")
    @Expose
    private KeyValue [] LogSubCategory;

    /**
     * Get 产品名 
     * @return Product 产品名
     */
    public String getProduct() {
        return this.Product;
    }

    /**
     * Set 产品名
     * @param Product 产品名
     */
    public void setProduct(String Product) {
        this.Product = Product;
    }

    /**
     * Get 产品名 
     * @return ProductName 产品名
     */
    public String getProductName() {
        return this.ProductName;
    }

    /**
     * Set 产品名
     * @param ProductName 产品名
     */
    public void setProductName(String ProductName) {
        this.ProductName = ProductName;
    }

    /**
     * Get 产品分类 
     * @return LogCategory 产品分类
     */
    public String getLogCategory() {
        return this.LogCategory;
    }

    /**
     * Set 产品分类
     * @param LogCategory 产品分类
     */
    public void setLogCategory(String LogCategory) {
        this.LogCategory = LogCategory;
    }

    /**
     * Get 产品分类名称 
     * @return LogCategoryName 产品分类名称
     */
    public String getLogCategoryName() {
        return this.LogCategoryName;
    }

    /**
     * Set 产品分类名称
     * @param LogCategoryName 产品分类名称
     */
    public void setLogCategoryName(String LogCategoryName) {
        this.LogCategoryName = LogCategoryName;
    }

    /**
     * Get 产品子分类 
     * @return LogSubCategory 产品子分类
     */
    public KeyValue [] getLogSubCategory() {
        return this.LogSubCategory;
    }

    /**
     * Set 产品子分类
     * @param LogSubCategory 产品子分类
     */
    public void setLogSubCategory(KeyValue [] LogSubCategory) {
        this.LogSubCategory = LogSubCategory;
    }

    public LogAnalysisProductCategory() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LogAnalysisProductCategory(LogAnalysisProductCategory source) {
        if (source.Product != null) {
            this.Product = new String(source.Product);
        }
        if (source.ProductName != null) {
            this.ProductName = new String(source.ProductName);
        }
        if (source.LogCategory != null) {
            this.LogCategory = new String(source.LogCategory);
        }
        if (source.LogCategoryName != null) {
            this.LogCategoryName = new String(source.LogCategoryName);
        }
        if (source.LogSubCategory != null) {
            this.LogSubCategory = new KeyValue[source.LogSubCategory.length];
            for (int i = 0; i < source.LogSubCategory.length; i++) {
                this.LogSubCategory[i] = new KeyValue(source.LogSubCategory[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Product", this.Product);
        this.setParamSimple(map, prefix + "ProductName", this.ProductName);
        this.setParamSimple(map, prefix + "LogCategory", this.LogCategory);
        this.setParamSimple(map, prefix + "LogCategoryName", this.LogCategoryName);
        this.setParamArrayObj(map, prefix + "LogSubCategory.", this.LogSubCategory);

    }
}

