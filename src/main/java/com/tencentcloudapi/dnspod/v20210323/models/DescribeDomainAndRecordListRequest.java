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
package com.tencentcloudapi.dnspod.v20210323.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeDomainAndRecordListRequest extends AbstractModel {

    /**
    * <p>搜索所有域名。AllDomain、GroupIdList、DomainList、DomainIdList 参数传任一个即可。优先级为：AllDomain &gt; GroupIdList  &gt; DomainList &gt; DomainIdList。</p>
    */
    @SerializedName("AllDomain")
    @Expose
    private String AllDomain;

    /**
    * <p>要搜索的域名列表。</p>
    */
    @SerializedName("DomainList")
    @Expose
    private String [] DomainList;

    /**
    * <p>要搜索的域名 ID 列表。</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/56173">DescribeDomain</a></p>
    */
    @SerializedName("DomainIdList")
    @Expose
    private Long [] DomainIdList;

    /**
    * <p>要搜索的域名分组 ID 列表。</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/80523">DescribeDomainGroupList</a></p>
    */
    @SerializedName("GroupIdList")
    @Expose
    private Long [] GroupIdList;

    /**
    * <p>记录类型筛选</p>
    */
    @SerializedName("RecordType")
    @Expose
    private String RecordType;

    /**
    * <p>子域名筛选</p>
    */
    @SerializedName("SubKeyword")
    @Expose
    private String SubKeyword;

    /**
    * <p>记录值筛选</p>
    */
    @SerializedName("ValueKeyword")
    @Expose
    private String ValueKeyword;

    /**
    * <p>线路筛选</p>
    */
    @SerializedName("Area")
    @Expose
    private String Area;

    /**
    * <p>备注筛选</p>
    */
    @SerializedName("Remark")
    @Expose
    private String Remark;

    /**
    * <p>记录状态筛选<br>1：正常<br>0：暂停</p>
    */
    @SerializedName("Enabled")
    @Expose
    private String Enabled;

    /**
     * Get <p>搜索所有域名。AllDomain、GroupIdList、DomainList、DomainIdList 参数传任一个即可。优先级为：AllDomain &gt; GroupIdList  &gt; DomainList &gt; DomainIdList。</p> 
     * @return AllDomain <p>搜索所有域名。AllDomain、GroupIdList、DomainList、DomainIdList 参数传任一个即可。优先级为：AllDomain &gt; GroupIdList  &gt; DomainList &gt; DomainIdList。</p>
     */
    public String getAllDomain() {
        return this.AllDomain;
    }

    /**
     * Set <p>搜索所有域名。AllDomain、GroupIdList、DomainList、DomainIdList 参数传任一个即可。优先级为：AllDomain &gt; GroupIdList  &gt; DomainList &gt; DomainIdList。</p>
     * @param AllDomain <p>搜索所有域名。AllDomain、GroupIdList、DomainList、DomainIdList 参数传任一个即可。优先级为：AllDomain &gt; GroupIdList  &gt; DomainList &gt; DomainIdList。</p>
     */
    public void setAllDomain(String AllDomain) {
        this.AllDomain = AllDomain;
    }

    /**
     * Get <p>要搜索的域名列表。</p> 
     * @return DomainList <p>要搜索的域名列表。</p>
     */
    public String [] getDomainList() {
        return this.DomainList;
    }

    /**
     * Set <p>要搜索的域名列表。</p>
     * @param DomainList <p>要搜索的域名列表。</p>
     */
    public void setDomainList(String [] DomainList) {
        this.DomainList = DomainList;
    }

    /**
     * Get <p>要搜索的域名 ID 列表。</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/56173">DescribeDomain</a></p> 
     * @return DomainIdList <p>要搜索的域名 ID 列表。</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/56173">DescribeDomain</a></p>
     */
    public Long [] getDomainIdList() {
        return this.DomainIdList;
    }

    /**
     * Set <p>要搜索的域名 ID 列表。</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/56173">DescribeDomain</a></p>
     * @param DomainIdList <p>要搜索的域名 ID 列表。</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/56173">DescribeDomain</a></p>
     */
    public void setDomainIdList(Long [] DomainIdList) {
        this.DomainIdList = DomainIdList;
    }

    /**
     * Get <p>要搜索的域名分组 ID 列表。</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/80523">DescribeDomainGroupList</a></p> 
     * @return GroupIdList <p>要搜索的域名分组 ID 列表。</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/80523">DescribeDomainGroupList</a></p>
     */
    public Long [] getGroupIdList() {
        return this.GroupIdList;
    }

    /**
     * Set <p>要搜索的域名分组 ID 列表。</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/80523">DescribeDomainGroupList</a></p>
     * @param GroupIdList <p>要搜索的域名分组 ID 列表。</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/80523">DescribeDomainGroupList</a></p>
     */
    public void setGroupIdList(Long [] GroupIdList) {
        this.GroupIdList = GroupIdList;
    }

    /**
     * Get <p>记录类型筛选</p> 
     * @return RecordType <p>记录类型筛选</p>
     */
    public String getRecordType() {
        return this.RecordType;
    }

    /**
     * Set <p>记录类型筛选</p>
     * @param RecordType <p>记录类型筛选</p>
     */
    public void setRecordType(String RecordType) {
        this.RecordType = RecordType;
    }

    /**
     * Get <p>子域名筛选</p> 
     * @return SubKeyword <p>子域名筛选</p>
     */
    public String getSubKeyword() {
        return this.SubKeyword;
    }

    /**
     * Set <p>子域名筛选</p>
     * @param SubKeyword <p>子域名筛选</p>
     */
    public void setSubKeyword(String SubKeyword) {
        this.SubKeyword = SubKeyword;
    }

    /**
     * Get <p>记录值筛选</p> 
     * @return ValueKeyword <p>记录值筛选</p>
     */
    public String getValueKeyword() {
        return this.ValueKeyword;
    }

    /**
     * Set <p>记录值筛选</p>
     * @param ValueKeyword <p>记录值筛选</p>
     */
    public void setValueKeyword(String ValueKeyword) {
        this.ValueKeyword = ValueKeyword;
    }

    /**
     * Get <p>线路筛选</p> 
     * @return Area <p>线路筛选</p>
     */
    public String getArea() {
        return this.Area;
    }

    /**
     * Set <p>线路筛选</p>
     * @param Area <p>线路筛选</p>
     */
    public void setArea(String Area) {
        this.Area = Area;
    }

    /**
     * Get <p>备注筛选</p> 
     * @return Remark <p>备注筛选</p>
     */
    public String getRemark() {
        return this.Remark;
    }

    /**
     * Set <p>备注筛选</p>
     * @param Remark <p>备注筛选</p>
     */
    public void setRemark(String Remark) {
        this.Remark = Remark;
    }

    /**
     * Get <p>记录状态筛选<br>1：正常<br>0：暂停</p> 
     * @return Enabled <p>记录状态筛选<br>1：正常<br>0：暂停</p>
     */
    public String getEnabled() {
        return this.Enabled;
    }

    /**
     * Set <p>记录状态筛选<br>1：正常<br>0：暂停</p>
     * @param Enabled <p>记录状态筛选<br>1：正常<br>0：暂停</p>
     */
    public void setEnabled(String Enabled) {
        this.Enabled = Enabled;
    }

    public DescribeDomainAndRecordListRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeDomainAndRecordListRequest(DescribeDomainAndRecordListRequest source) {
        if (source.AllDomain != null) {
            this.AllDomain = new String(source.AllDomain);
        }
        if (source.DomainList != null) {
            this.DomainList = new String[source.DomainList.length];
            for (int i = 0; i < source.DomainList.length; i++) {
                this.DomainList[i] = new String(source.DomainList[i]);
            }
        }
        if (source.DomainIdList != null) {
            this.DomainIdList = new Long[source.DomainIdList.length];
            for (int i = 0; i < source.DomainIdList.length; i++) {
                this.DomainIdList[i] = new Long(source.DomainIdList[i]);
            }
        }
        if (source.GroupIdList != null) {
            this.GroupIdList = new Long[source.GroupIdList.length];
            for (int i = 0; i < source.GroupIdList.length; i++) {
                this.GroupIdList[i] = new Long(source.GroupIdList[i]);
            }
        }
        if (source.RecordType != null) {
            this.RecordType = new String(source.RecordType);
        }
        if (source.SubKeyword != null) {
            this.SubKeyword = new String(source.SubKeyword);
        }
        if (source.ValueKeyword != null) {
            this.ValueKeyword = new String(source.ValueKeyword);
        }
        if (source.Area != null) {
            this.Area = new String(source.Area);
        }
        if (source.Remark != null) {
            this.Remark = new String(source.Remark);
        }
        if (source.Enabled != null) {
            this.Enabled = new String(source.Enabled);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AllDomain", this.AllDomain);
        this.setParamArraySimple(map, prefix + "DomainList.", this.DomainList);
        this.setParamArraySimple(map, prefix + "DomainIdList.", this.DomainIdList);
        this.setParamArraySimple(map, prefix + "GroupIdList.", this.GroupIdList);
        this.setParamSimple(map, prefix + "RecordType", this.RecordType);
        this.setParamSimple(map, prefix + "SubKeyword", this.SubKeyword);
        this.setParamSimple(map, prefix + "ValueKeyword", this.ValueKeyword);
        this.setParamSimple(map, prefix + "Area", this.Area);
        this.setParamSimple(map, prefix + "Remark", this.Remark);
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);

    }
}

