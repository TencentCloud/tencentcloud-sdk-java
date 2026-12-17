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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeKVNamespacesRequest extends AbstractModel {

    /**
    * <p>站点 ID，须显式指定，至少包含一个非空白字符</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>精确筛选命名空间 ID，至少包含一个非空白字符</p>
    */
    @SerializedName("NamespaceId")
    @Expose
    private String NamespaceId;

    /**
    * <p>按名称精确相等过滤，不支持 LIKE 模糊匹配。限 1–63 个 ASCII 字母、数字、下划线或短横线</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>从第几行开始返回（从 0 计，不是页码）。仅接受非负安全整数，默认 0</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>每页最多返回的行数，取值为 1–100 的整数，默认 20</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
     * Get <p>站点 ID，须显式指定，至少包含一个非空白字符</p> 
     * @return ZoneId <p>站点 ID，须显式指定，至少包含一个非空白字符</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>站点 ID，须显式指定，至少包含一个非空白字符</p>
     * @param ZoneId <p>站点 ID，须显式指定，至少包含一个非空白字符</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>精确筛选命名空间 ID，至少包含一个非空白字符</p> 
     * @return NamespaceId <p>精确筛选命名空间 ID，至少包含一个非空白字符</p>
     */
    public String getNamespaceId() {
        return this.NamespaceId;
    }

    /**
     * Set <p>精确筛选命名空间 ID，至少包含一个非空白字符</p>
     * @param NamespaceId <p>精确筛选命名空间 ID，至少包含一个非空白字符</p>
     */
    public void setNamespaceId(String NamespaceId) {
        this.NamespaceId = NamespaceId;
    }

    /**
     * Get <p>按名称精确相等过滤，不支持 LIKE 模糊匹配。限 1–63 个 ASCII 字母、数字、下划线或短横线</p> 
     * @return Name <p>按名称精确相等过滤，不支持 LIKE 模糊匹配。限 1–63 个 ASCII 字母、数字、下划线或短横线</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>按名称精确相等过滤，不支持 LIKE 模糊匹配。限 1–63 个 ASCII 字母、数字、下划线或短横线</p>
     * @param Name <p>按名称精确相等过滤，不支持 LIKE 模糊匹配。限 1–63 个 ASCII 字母、数字、下划线或短横线</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>从第几行开始返回（从 0 计，不是页码）。仅接受非负安全整数，默认 0</p> 
     * @return Offset <p>从第几行开始返回（从 0 计，不是页码）。仅接受非负安全整数，默认 0</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>从第几行开始返回（从 0 计，不是页码）。仅接受非负安全整数，默认 0</p>
     * @param Offset <p>从第几行开始返回（从 0 计，不是页码）。仅接受非负安全整数，默认 0</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>每页最多返回的行数，取值为 1–100 的整数，默认 20</p> 
     * @return Limit <p>每页最多返回的行数，取值为 1–100 的整数，默认 20</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>每页最多返回的行数，取值为 1–100 的整数，默认 20</p>
     * @param Limit <p>每页最多返回的行数，取值为 1–100 的整数，默认 20</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    public DescribeKVNamespacesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeKVNamespacesRequest(DescribeKVNamespacesRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.NamespaceId != null) {
            this.NamespaceId = new String(source.NamespaceId);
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
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "NamespaceId", this.NamespaceId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);

    }
}

