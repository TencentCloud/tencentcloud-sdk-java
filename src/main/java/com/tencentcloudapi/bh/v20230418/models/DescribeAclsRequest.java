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
package com.tencentcloudapi.bh.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeAclsRequest extends AbstractModel {

    /**
    * <p>访问权限ID集合</p>
    */
    @SerializedName("IdSet")
    @Expose
    private Long [] IdSet;

    /**
    * <p>访问权限名称，模糊查询，最长64字符</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>分页偏移位置，默认值为0</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>每页条目数量，默认20，最大500</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>是否根据Name进行精确查询，默认值false</p>
    */
    @SerializedName("Exact")
    @Expose
    private Boolean Exact;

    /**
    * <p>有访问权限的用户ID集合</p>
    */
    @SerializedName("AuthorizedUserIdSet")
    @Expose
    private Long [] AuthorizedUserIdSet;

    /**
    * <p>有访问权限的资产ID集合</p>
    */
    @SerializedName("AuthorizedDeviceIdSet")
    @Expose
    private Long [] AuthorizedDeviceIdSet;

    /**
    * <p>有访问权限的应用资产ID集合</p>
    */
    @SerializedName("AuthorizedAppAssetIdSet")
    @Expose
    private Long [] AuthorizedAppAssetIdSet;

    /**
    * <p>访问权限状态</p><p>枚举值：</p><ul><li>0： 所有状态</li><li>1： 已生效</li><li>2： 未生效</li><li>3： 已过期</li></ul><p>默认值：0</p>
    */
    @SerializedName("Status")
    @Expose
    private Long Status;

    /**
    * <p>访问权限状态，1 - 已生效，2 - 未生效，3 - 已过期</p>
    */
    @SerializedName("StatusSet")
    @Expose
    private Long [] StatusSet;

    /**
    * <p>部门ID，用于过滤属于某个部门的访问权限</p>
    */
    @SerializedName("DepartmentId")
    @Expose
    private String DepartmentId;

    /**
    * <p>是否根据AuthorizedDeviceIdSet,对资产账号进行精确匹配，默认false, 设置true时，确保AuthorizedDeviceIdSet只有一个元素</p>
    */
    @SerializedName("ExactAccount")
    @Expose
    private Boolean ExactAccount;

    /**
    * <p>过滤数组</p>
    */
    @SerializedName("Filters")
    @Expose
    private Filter [] Filters;

    /**
     * Get <p>访问权限ID集合</p> 
     * @return IdSet <p>访问权限ID集合</p>
     */
    public Long [] getIdSet() {
        return this.IdSet;
    }

    /**
     * Set <p>访问权限ID集合</p>
     * @param IdSet <p>访问权限ID集合</p>
     */
    public void setIdSet(Long [] IdSet) {
        this.IdSet = IdSet;
    }

    /**
     * Get <p>访问权限名称，模糊查询，最长64字符</p> 
     * @return Name <p>访问权限名称，模糊查询，最长64字符</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>访问权限名称，模糊查询，最长64字符</p>
     * @param Name <p>访问权限名称，模糊查询，最长64字符</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>分页偏移位置，默认值为0</p> 
     * @return Offset <p>分页偏移位置，默认值为0</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>分页偏移位置，默认值为0</p>
     * @param Offset <p>分页偏移位置，默认值为0</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>每页条目数量，默认20，最大500</p> 
     * @return Limit <p>每页条目数量，默认20，最大500</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>每页条目数量，默认20，最大500</p>
     * @param Limit <p>每页条目数量，默认20，最大500</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>是否根据Name进行精确查询，默认值false</p> 
     * @return Exact <p>是否根据Name进行精确查询，默认值false</p>
     */
    public Boolean getExact() {
        return this.Exact;
    }

    /**
     * Set <p>是否根据Name进行精确查询，默认值false</p>
     * @param Exact <p>是否根据Name进行精确查询，默认值false</p>
     */
    public void setExact(Boolean Exact) {
        this.Exact = Exact;
    }

    /**
     * Get <p>有访问权限的用户ID集合</p> 
     * @return AuthorizedUserIdSet <p>有访问权限的用户ID集合</p>
     */
    public Long [] getAuthorizedUserIdSet() {
        return this.AuthorizedUserIdSet;
    }

    /**
     * Set <p>有访问权限的用户ID集合</p>
     * @param AuthorizedUserIdSet <p>有访问权限的用户ID集合</p>
     */
    public void setAuthorizedUserIdSet(Long [] AuthorizedUserIdSet) {
        this.AuthorizedUserIdSet = AuthorizedUserIdSet;
    }

    /**
     * Get <p>有访问权限的资产ID集合</p> 
     * @return AuthorizedDeviceIdSet <p>有访问权限的资产ID集合</p>
     */
    public Long [] getAuthorizedDeviceIdSet() {
        return this.AuthorizedDeviceIdSet;
    }

    /**
     * Set <p>有访问权限的资产ID集合</p>
     * @param AuthorizedDeviceIdSet <p>有访问权限的资产ID集合</p>
     */
    public void setAuthorizedDeviceIdSet(Long [] AuthorizedDeviceIdSet) {
        this.AuthorizedDeviceIdSet = AuthorizedDeviceIdSet;
    }

    /**
     * Get <p>有访问权限的应用资产ID集合</p> 
     * @return AuthorizedAppAssetIdSet <p>有访问权限的应用资产ID集合</p>
     */
    public Long [] getAuthorizedAppAssetIdSet() {
        return this.AuthorizedAppAssetIdSet;
    }

    /**
     * Set <p>有访问权限的应用资产ID集合</p>
     * @param AuthorizedAppAssetIdSet <p>有访问权限的应用资产ID集合</p>
     */
    public void setAuthorizedAppAssetIdSet(Long [] AuthorizedAppAssetIdSet) {
        this.AuthorizedAppAssetIdSet = AuthorizedAppAssetIdSet;
    }

    /**
     * Get <p>访问权限状态</p><p>枚举值：</p><ul><li>0： 所有状态</li><li>1： 已生效</li><li>2： 未生效</li><li>3： 已过期</li></ul><p>默认值：0</p> 
     * @return Status <p>访问权限状态</p><p>枚举值：</p><ul><li>0： 所有状态</li><li>1： 已生效</li><li>2： 未生效</li><li>3： 已过期</li></ul><p>默认值：0</p>
     */
    public Long getStatus() {
        return this.Status;
    }

    /**
     * Set <p>访问权限状态</p><p>枚举值：</p><ul><li>0： 所有状态</li><li>1： 已生效</li><li>2： 未生效</li><li>3： 已过期</li></ul><p>默认值：0</p>
     * @param Status <p>访问权限状态</p><p>枚举值：</p><ul><li>0： 所有状态</li><li>1： 已生效</li><li>2： 未生效</li><li>3： 已过期</li></ul><p>默认值：0</p>
     */
    public void setStatus(Long Status) {
        this.Status = Status;
    }

    /**
     * Get <p>访问权限状态，1 - 已生效，2 - 未生效，3 - 已过期</p> 
     * @return StatusSet <p>访问权限状态，1 - 已生效，2 - 未生效，3 - 已过期</p>
     */
    public Long [] getStatusSet() {
        return this.StatusSet;
    }

    /**
     * Set <p>访问权限状态，1 - 已生效，2 - 未生效，3 - 已过期</p>
     * @param StatusSet <p>访问权限状态，1 - 已生效，2 - 未生效，3 - 已过期</p>
     */
    public void setStatusSet(Long [] StatusSet) {
        this.StatusSet = StatusSet;
    }

    /**
     * Get <p>部门ID，用于过滤属于某个部门的访问权限</p> 
     * @return DepartmentId <p>部门ID，用于过滤属于某个部门的访问权限</p>
     */
    public String getDepartmentId() {
        return this.DepartmentId;
    }

    /**
     * Set <p>部门ID，用于过滤属于某个部门的访问权限</p>
     * @param DepartmentId <p>部门ID，用于过滤属于某个部门的访问权限</p>
     */
    public void setDepartmentId(String DepartmentId) {
        this.DepartmentId = DepartmentId;
    }

    /**
     * Get <p>是否根据AuthorizedDeviceIdSet,对资产账号进行精确匹配，默认false, 设置true时，确保AuthorizedDeviceIdSet只有一个元素</p> 
     * @return ExactAccount <p>是否根据AuthorizedDeviceIdSet,对资产账号进行精确匹配，默认false, 设置true时，确保AuthorizedDeviceIdSet只有一个元素</p>
     */
    public Boolean getExactAccount() {
        return this.ExactAccount;
    }

    /**
     * Set <p>是否根据AuthorizedDeviceIdSet,对资产账号进行精确匹配，默认false, 设置true时，确保AuthorizedDeviceIdSet只有一个元素</p>
     * @param ExactAccount <p>是否根据AuthorizedDeviceIdSet,对资产账号进行精确匹配，默认false, 设置true时，确保AuthorizedDeviceIdSet只有一个元素</p>
     */
    public void setExactAccount(Boolean ExactAccount) {
        this.ExactAccount = ExactAccount;
    }

    /**
     * Get <p>过滤数组</p> 
     * @return Filters <p>过滤数组</p>
     */
    public Filter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>过滤数组</p>
     * @param Filters <p>过滤数组</p>
     */
    public void setFilters(Filter [] Filters) {
        this.Filters = Filters;
    }

    public DescribeAclsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAclsRequest(DescribeAclsRequest source) {
        if (source.IdSet != null) {
            this.IdSet = new Long[source.IdSet.length];
            for (int i = 0; i < source.IdSet.length; i++) {
                this.IdSet[i] = new Long(source.IdSet[i]);
            }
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
        if (source.Exact != null) {
            this.Exact = new Boolean(source.Exact);
        }
        if (source.AuthorizedUserIdSet != null) {
            this.AuthorizedUserIdSet = new Long[source.AuthorizedUserIdSet.length];
            for (int i = 0; i < source.AuthorizedUserIdSet.length; i++) {
                this.AuthorizedUserIdSet[i] = new Long(source.AuthorizedUserIdSet[i]);
            }
        }
        if (source.AuthorizedDeviceIdSet != null) {
            this.AuthorizedDeviceIdSet = new Long[source.AuthorizedDeviceIdSet.length];
            for (int i = 0; i < source.AuthorizedDeviceIdSet.length; i++) {
                this.AuthorizedDeviceIdSet[i] = new Long(source.AuthorizedDeviceIdSet[i]);
            }
        }
        if (source.AuthorizedAppAssetIdSet != null) {
            this.AuthorizedAppAssetIdSet = new Long[source.AuthorizedAppAssetIdSet.length];
            for (int i = 0; i < source.AuthorizedAppAssetIdSet.length; i++) {
                this.AuthorizedAppAssetIdSet[i] = new Long(source.AuthorizedAppAssetIdSet[i]);
            }
        }
        if (source.Status != null) {
            this.Status = new Long(source.Status);
        }
        if (source.StatusSet != null) {
            this.StatusSet = new Long[source.StatusSet.length];
            for (int i = 0; i < source.StatusSet.length; i++) {
                this.StatusSet[i] = new Long(source.StatusSet[i]);
            }
        }
        if (source.DepartmentId != null) {
            this.DepartmentId = new String(source.DepartmentId);
        }
        if (source.ExactAccount != null) {
            this.ExactAccount = new Boolean(source.ExactAccount);
        }
        if (source.Filters != null) {
            this.Filters = new Filter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new Filter(source.Filters[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "IdSet.", this.IdSet);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Exact", this.Exact);
        this.setParamArraySimple(map, prefix + "AuthorizedUserIdSet.", this.AuthorizedUserIdSet);
        this.setParamArraySimple(map, prefix + "AuthorizedDeviceIdSet.", this.AuthorizedDeviceIdSet);
        this.setParamArraySimple(map, prefix + "AuthorizedAppAssetIdSet.", this.AuthorizedAppAssetIdSet);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamArraySimple(map, prefix + "StatusSet.", this.StatusSet);
        this.setParamSimple(map, prefix + "DepartmentId", this.DepartmentId);
        this.setParamSimple(map, prefix + "ExactAccount", this.ExactAccount);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);

    }
}

