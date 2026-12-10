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

public class SaleRegionInfo extends AbstractModel {

    /**
    * <p>地域标识，如 ap-guangzhou</p>
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * <p>地域名称，如 广州地域</p>
    */
    @SerializedName("RegionName")
    @Expose
    private String RegionName;

    /**
    * <p>地域是否开放售卖。取值：1-可售卖，0-不可售卖</p>
    */
    @SerializedName("Enable")
    @Expose
    private Long Enable;

    /**
    * <p>该地域下的可用区列表，仅包含已开放售卖的可用区</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ZoneList")
    @Expose
    private SaleZoneInfo [] ZoneList;

    /**
     * Get <p>地域标识，如 ap-guangzhou</p> 
     * @return Region <p>地域标识，如 ap-guangzhou</p>
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set <p>地域标识，如 ap-guangzhou</p>
     * @param Region <p>地域标识，如 ap-guangzhou</p>
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get <p>地域名称，如 广州地域</p> 
     * @return RegionName <p>地域名称，如 广州地域</p>
     */
    public String getRegionName() {
        return this.RegionName;
    }

    /**
     * Set <p>地域名称，如 广州地域</p>
     * @param RegionName <p>地域名称，如 广州地域</p>
     */
    public void setRegionName(String RegionName) {
        this.RegionName = RegionName;
    }

    /**
     * Get <p>地域是否开放售卖。取值：1-可售卖，0-不可售卖</p> 
     * @return Enable <p>地域是否开放售卖。取值：1-可售卖，0-不可售卖</p>
     */
    public Long getEnable() {
        return this.Enable;
    }

    /**
     * Set <p>地域是否开放售卖。取值：1-可售卖，0-不可售卖</p>
     * @param Enable <p>地域是否开放售卖。取值：1-可售卖，0-不可售卖</p>
     */
    public void setEnable(Long Enable) {
        this.Enable = Enable;
    }

    /**
     * Get <p>该地域下的可用区列表，仅包含已开放售卖的可用区</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ZoneList <p>该地域下的可用区列表，仅包含已开放售卖的可用区</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SaleZoneInfo [] getZoneList() {
        return this.ZoneList;
    }

    /**
     * Set <p>该地域下的可用区列表，仅包含已开放售卖的可用区</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ZoneList <p>该地域下的可用区列表，仅包含已开放售卖的可用区</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setZoneList(SaleZoneInfo [] ZoneList) {
        this.ZoneList = ZoneList;
    }

    public SaleRegionInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SaleRegionInfo(SaleRegionInfo source) {
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.RegionName != null) {
            this.RegionName = new String(source.RegionName);
        }
        if (source.Enable != null) {
            this.Enable = new Long(source.Enable);
        }
        if (source.ZoneList != null) {
            this.ZoneList = new SaleZoneInfo[source.ZoneList.length];
            for (int i = 0; i < source.ZoneList.length; i++) {
                this.ZoneList[i] = new SaleZoneInfo(source.ZoneList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "RegionName", this.RegionName);
        this.setParamSimple(map, prefix + "Enable", this.Enable);
        this.setParamArrayObj(map, prefix + "ZoneList.", this.ZoneList);

    }
}

