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
package com.tencentcloudapi.cloudapp.v20220530.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DosageData extends AbstractModel {

    /**
    * <p>用量唯一ID，用来标识唯一一条用量</p>
    */
    @SerializedName("DosageId")
    @Expose
    private String DosageId;

    /**
    * <p>用量值（长整型数值）。需要小数数值时，可按用量单位缩放(小时-&gt;秒)，或者按10^8放大。dosage&gt;=0</p>
    */
    @SerializedName("Dosage")
    @Expose
    private Long Dosage;

    /**
    * <p>开始时间，格式固定为：yyyy-MM-dd HH:mm:ss。以北京时间为时区。</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>结束时间，格式固定为：yyyy-MM-dd HH:mm:ss。以北京时间为时区。</p><p>如果是时长类型用量，Dosage取值需和 EndTime、StartTime的间隔时间保持一致，即满足 Dosage = EndTime - StartTime。EndTime不能低于计量的时间窗口</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>推量数据属性</p>
    */
    @SerializedName("Attributes")
    @Expose
    private DosageAttribute [] Attributes;

    /**
     * Get <p>用量唯一ID，用来标识唯一一条用量</p> 
     * @return DosageId <p>用量唯一ID，用来标识唯一一条用量</p>
     */
    public String getDosageId() {
        return this.DosageId;
    }

    /**
     * Set <p>用量唯一ID，用来标识唯一一条用量</p>
     * @param DosageId <p>用量唯一ID，用来标识唯一一条用量</p>
     */
    public void setDosageId(String DosageId) {
        this.DosageId = DosageId;
    }

    /**
     * Get <p>用量值（长整型数值）。需要小数数值时，可按用量单位缩放(小时-&gt;秒)，或者按10^8放大。dosage&gt;=0</p> 
     * @return Dosage <p>用量值（长整型数值）。需要小数数值时，可按用量单位缩放(小时-&gt;秒)，或者按10^8放大。dosage&gt;=0</p>
     */
    public Long getDosage() {
        return this.Dosage;
    }

    /**
     * Set <p>用量值（长整型数值）。需要小数数值时，可按用量单位缩放(小时-&gt;秒)，或者按10^8放大。dosage&gt;=0</p>
     * @param Dosage <p>用量值（长整型数值）。需要小数数值时，可按用量单位缩放(小时-&gt;秒)，或者按10^8放大。dosage&gt;=0</p>
     */
    public void setDosage(Long Dosage) {
        this.Dosage = Dosage;
    }

    /**
     * Get <p>开始时间，格式固定为：yyyy-MM-dd HH:mm:ss。以北京时间为时区。</p> 
     * @return StartTime <p>开始时间，格式固定为：yyyy-MM-dd HH:mm:ss。以北京时间为时区。</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>开始时间，格式固定为：yyyy-MM-dd HH:mm:ss。以北京时间为时区。</p>
     * @param StartTime <p>开始时间，格式固定为：yyyy-MM-dd HH:mm:ss。以北京时间为时区。</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>结束时间，格式固定为：yyyy-MM-dd HH:mm:ss。以北京时间为时区。</p><p>如果是时长类型用量，Dosage取值需和 EndTime、StartTime的间隔时间保持一致，即满足 Dosage = EndTime - StartTime。EndTime不能低于计量的时间窗口</p> 
     * @return EndTime <p>结束时间，格式固定为：yyyy-MM-dd HH:mm:ss。以北京时间为时区。</p><p>如果是时长类型用量，Dosage取值需和 EndTime、StartTime的间隔时间保持一致，即满足 Dosage = EndTime - StartTime。EndTime不能低于计量的时间窗口</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>结束时间，格式固定为：yyyy-MM-dd HH:mm:ss。以北京时间为时区。</p><p>如果是时长类型用量，Dosage取值需和 EndTime、StartTime的间隔时间保持一致，即满足 Dosage = EndTime - StartTime。EndTime不能低于计量的时间窗口</p>
     * @param EndTime <p>结束时间，格式固定为：yyyy-MM-dd HH:mm:ss。以北京时间为时区。</p><p>如果是时长类型用量，Dosage取值需和 EndTime、StartTime的间隔时间保持一致，即满足 Dosage = EndTime - StartTime。EndTime不能低于计量的时间窗口</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>推量数据属性</p> 
     * @return Attributes <p>推量数据属性</p>
     */
    public DosageAttribute [] getAttributes() {
        return this.Attributes;
    }

    /**
     * Set <p>推量数据属性</p>
     * @param Attributes <p>推量数据属性</p>
     */
    public void setAttributes(DosageAttribute [] Attributes) {
        this.Attributes = Attributes;
    }

    public DosageData() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DosageData(DosageData source) {
        if (source.DosageId != null) {
            this.DosageId = new String(source.DosageId);
        }
        if (source.Dosage != null) {
            this.Dosage = new Long(source.Dosage);
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.Attributes != null) {
            this.Attributes = new DosageAttribute[source.Attributes.length];
            for (int i = 0; i < source.Attributes.length; i++) {
                this.Attributes[i] = new DosageAttribute(source.Attributes[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DosageId", this.DosageId);
        this.setParamSimple(map, prefix + "Dosage", this.Dosage);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamArrayObj(map, prefix + "Attributes.", this.Attributes);

    }
}

