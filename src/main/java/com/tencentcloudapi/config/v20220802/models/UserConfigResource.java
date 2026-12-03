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
package com.tencentcloudapi.config.v20220802.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class UserConfigResource extends AbstractModel {

    /**
    * <p>产品</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Product")
    @Expose
    private String Product;

    /**
    * <p>产品名</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ProductName")
    @Expose
    private String ProductName;

    /**
    * <p>资源类型</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ResourceType")
    @Expose
    private String ResourceType;

    /**
    * <p>资源类型名</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ResourceTypeName")
    @Expose
    private String ResourceTypeName;

    /**
    * <p>更新时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * <p>资源类型英文字段</p>
    */
    @SerializedName("ResourceTypeNameEn")
    @Expose
    private String ResourceTypeNameEn;

    /**
    * <p>产品名称英文字段</p>
    */
    @SerializedName("ProductNameEn")
    @Expose
    private String ProductNameEn;

    /**
     * Get <p>产品</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Product <p>产品</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getProduct() {
        return this.Product;
    }

    /**
     * Set <p>产品</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Product <p>产品</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setProduct(String Product) {
        this.Product = Product;
    }

    /**
     * Get <p>产品名</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ProductName <p>产品名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getProductName() {
        return this.ProductName;
    }

    /**
     * Set <p>产品名</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ProductName <p>产品名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setProductName(String ProductName) {
        this.ProductName = ProductName;
    }

    /**
     * Get <p>资源类型</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ResourceType <p>资源类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getResourceType() {
        return this.ResourceType;
    }

    /**
     * Set <p>资源类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ResourceType <p>资源类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setResourceType(String ResourceType) {
        this.ResourceType = ResourceType;
    }

    /**
     * Get <p>资源类型名</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ResourceTypeName <p>资源类型名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getResourceTypeName() {
        return this.ResourceTypeName;
    }

    /**
     * Set <p>资源类型名</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ResourceTypeName <p>资源类型名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setResourceTypeName(String ResourceTypeName) {
        this.ResourceTypeName = ResourceTypeName;
    }

    /**
     * Get <p>更新时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UpdateTime <p>更新时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>更新时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param UpdateTime <p>更新时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>资源类型英文字段</p> 
     * @return ResourceTypeNameEn <p>资源类型英文字段</p>
     */
    public String getResourceTypeNameEn() {
        return this.ResourceTypeNameEn;
    }

    /**
     * Set <p>资源类型英文字段</p>
     * @param ResourceTypeNameEn <p>资源类型英文字段</p>
     */
    public void setResourceTypeNameEn(String ResourceTypeNameEn) {
        this.ResourceTypeNameEn = ResourceTypeNameEn;
    }

    /**
     * Get <p>产品名称英文字段</p> 
     * @return ProductNameEn <p>产品名称英文字段</p>
     */
    public String getProductNameEn() {
        return this.ProductNameEn;
    }

    /**
     * Set <p>产品名称英文字段</p>
     * @param ProductNameEn <p>产品名称英文字段</p>
     */
    public void setProductNameEn(String ProductNameEn) {
        this.ProductNameEn = ProductNameEn;
    }

    public UserConfigResource() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UserConfigResource(UserConfigResource source) {
        if (source.Product != null) {
            this.Product = new String(source.Product);
        }
        if (source.ProductName != null) {
            this.ProductName = new String(source.ProductName);
        }
        if (source.ResourceType != null) {
            this.ResourceType = new String(source.ResourceType);
        }
        if (source.ResourceTypeName != null) {
            this.ResourceTypeName = new String(source.ResourceTypeName);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.ResourceTypeNameEn != null) {
            this.ResourceTypeNameEn = new String(source.ResourceTypeNameEn);
        }
        if (source.ProductNameEn != null) {
            this.ProductNameEn = new String(source.ProductNameEn);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Product", this.Product);
        this.setParamSimple(map, prefix + "ProductName", this.ProductName);
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamSimple(map, prefix + "ResourceTypeName", this.ResourceTypeName);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "ResourceTypeNameEn", this.ResourceTypeNameEn);
        this.setParamSimple(map, prefix + "ProductNameEn", this.ProductNameEn);

    }
}

