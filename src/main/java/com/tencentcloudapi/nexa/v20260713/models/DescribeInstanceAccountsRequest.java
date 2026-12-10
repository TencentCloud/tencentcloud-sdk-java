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
package com.tencentcloudapi.nexa.v20260713.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeInstanceAccountsRequest extends AbstractModel {

    /**
    * <p>实例ID</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>账号名筛选，精确匹配（引擎侧按 User 等值过滤），不传返回全部</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>分页偏移量，从 0 开始，表示跳过前 N 条记录，默认 0</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>单次返回的记录数，取值范围 1-100，默认 10，超出范围返回 InvalidParameterValue</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
     * Get <p>实例ID</p> 
     * @return InstanceId <p>实例ID</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>实例ID</p>
     * @param InstanceId <p>实例ID</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>账号名筛选，精确匹配（引擎侧按 User 等值过滤），不传返回全部</p> 
     * @return Name <p>账号名筛选，精确匹配（引擎侧按 User 等值过滤），不传返回全部</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>账号名筛选，精确匹配（引擎侧按 User 等值过滤），不传返回全部</p>
     * @param Name <p>账号名筛选，精确匹配（引擎侧按 User 等值过滤），不传返回全部</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>分页偏移量，从 0 开始，表示跳过前 N 条记录，默认 0</p> 
     * @return Offset <p>分页偏移量，从 0 开始，表示跳过前 N 条记录，默认 0</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>分页偏移量，从 0 开始，表示跳过前 N 条记录，默认 0</p>
     * @param Offset <p>分页偏移量，从 0 开始，表示跳过前 N 条记录，默认 0</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>单次返回的记录数，取值范围 1-100，默认 10，超出范围返回 InvalidParameterValue</p> 
     * @return Limit <p>单次返回的记录数，取值范围 1-100，默认 10，超出范围返回 InvalidParameterValue</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>单次返回的记录数，取值范围 1-100，默认 10，超出范围返回 InvalidParameterValue</p>
     * @param Limit <p>单次返回的记录数，取值范围 1-100，默认 10，超出范围返回 InvalidParameterValue</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    public DescribeInstanceAccountsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeInstanceAccountsRequest(DescribeInstanceAccountsRequest source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);

    }
}

