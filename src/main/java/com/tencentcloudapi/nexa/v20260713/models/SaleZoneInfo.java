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

public class SaleZoneInfo extends AbstractModel {

    /**
    * <p>可用区标识，如 ap-guangzhou-6</p>
    */
    @SerializedName("Zone")
    @Expose
    private String Zone;

    /**
    * <p>可用区名称，如 广州六区</p>
    */
    @SerializedName("ZoneName")
    @Expose
    private String ZoneName;

    /**
    * <p>可用区是否开放售卖。取值：1-可售卖，0-不可售卖</p>
    */
    @SerializedName("Enable")
    @Expose
    private Long Enable;

    /**
    * <p>该可用区支持的磁盘类型。取值：CLOUD_PREMIUM-高性能云盘、CLOUD_SSD-云盘、CLOUD_HSSD-增强型云盘。创建实例时 DiskType 只能取本字段返回的值</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DiskTypes")
    @Expose
    private String [] DiskTypes;

    /**
     * Get <p>可用区标识，如 ap-guangzhou-6</p> 
     * @return Zone <p>可用区标识，如 ap-guangzhou-6</p>
     */
    public String getZone() {
        return this.Zone;
    }

    /**
     * Set <p>可用区标识，如 ap-guangzhou-6</p>
     * @param Zone <p>可用区标识，如 ap-guangzhou-6</p>
     */
    public void setZone(String Zone) {
        this.Zone = Zone;
    }

    /**
     * Get <p>可用区名称，如 广州六区</p> 
     * @return ZoneName <p>可用区名称，如 广州六区</p>
     */
    public String getZoneName() {
        return this.ZoneName;
    }

    /**
     * Set <p>可用区名称，如 广州六区</p>
     * @param ZoneName <p>可用区名称，如 广州六区</p>
     */
    public void setZoneName(String ZoneName) {
        this.ZoneName = ZoneName;
    }

    /**
     * Get <p>可用区是否开放售卖。取值：1-可售卖，0-不可售卖</p> 
     * @return Enable <p>可用区是否开放售卖。取值：1-可售卖，0-不可售卖</p>
     */
    public Long getEnable() {
        return this.Enable;
    }

    /**
     * Set <p>可用区是否开放售卖。取值：1-可售卖，0-不可售卖</p>
     * @param Enable <p>可用区是否开放售卖。取值：1-可售卖，0-不可售卖</p>
     */
    public void setEnable(Long Enable) {
        this.Enable = Enable;
    }

    /**
     * Get <p>该可用区支持的磁盘类型。取值：CLOUD_PREMIUM-高性能云盘、CLOUD_SSD-云盘、CLOUD_HSSD-增强型云盘。创建实例时 DiskType 只能取本字段返回的值</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DiskTypes <p>该可用区支持的磁盘类型。取值：CLOUD_PREMIUM-高性能云盘、CLOUD_SSD-云盘、CLOUD_HSSD-增强型云盘。创建实例时 DiskType 只能取本字段返回的值</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getDiskTypes() {
        return this.DiskTypes;
    }

    /**
     * Set <p>该可用区支持的磁盘类型。取值：CLOUD_PREMIUM-高性能云盘、CLOUD_SSD-云盘、CLOUD_HSSD-增强型云盘。创建实例时 DiskType 只能取本字段返回的值</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DiskTypes <p>该可用区支持的磁盘类型。取值：CLOUD_PREMIUM-高性能云盘、CLOUD_SSD-云盘、CLOUD_HSSD-增强型云盘。创建实例时 DiskType 只能取本字段返回的值</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDiskTypes(String [] DiskTypes) {
        this.DiskTypes = DiskTypes;
    }

    public SaleZoneInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SaleZoneInfo(SaleZoneInfo source) {
        if (source.Zone != null) {
            this.Zone = new String(source.Zone);
        }
        if (source.ZoneName != null) {
            this.ZoneName = new String(source.ZoneName);
        }
        if (source.Enable != null) {
            this.Enable = new Long(source.Enable);
        }
        if (source.DiskTypes != null) {
            this.DiskTypes = new String[source.DiskTypes.length];
            for (int i = 0; i < source.DiskTypes.length; i++) {
                this.DiskTypes[i] = new String(source.DiskTypes[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Zone", this.Zone);
        this.setParamSimple(map, prefix + "ZoneName", this.ZoneName);
        this.setParamSimple(map, prefix + "Enable", this.Enable);
        this.setParamArraySimple(map, prefix + "DiskTypes.", this.DiskTypes);

    }
}

