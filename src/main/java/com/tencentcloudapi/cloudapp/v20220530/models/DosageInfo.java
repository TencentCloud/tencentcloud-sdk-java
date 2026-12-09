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

public class DosageInfo extends AbstractModel {

    /**
    * <p>推量参数</p>
    */
    @SerializedName("DosageType")
    @Expose
    private String DosageType;

    /**
    * <p>按量计费项状态</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>按量计费项激活时间</p><p>参数格式：2025-11-28T18:10:00+08:00</p>
    */
    @SerializedName("ActivationDate")
    @Expose
    private String ActivationDate;

    /**
    * <p>按量计费项失活时间</p><p>参数格式：2025-11-28T18:10:00+08:00</p>
    */
    @SerializedName("DeactivationDate")
    @Expose
    private String DeactivationDate;

    /**
     * Get <p>推量参数</p> 
     * @return DosageType <p>推量参数</p>
     */
    public String getDosageType() {
        return this.DosageType;
    }

    /**
     * Set <p>推量参数</p>
     * @param DosageType <p>推量参数</p>
     */
    public void setDosageType(String DosageType) {
        this.DosageType = DosageType;
    }

    /**
     * Get <p>按量计费项状态</p> 
     * @return Status <p>按量计费项状态</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>按量计费项状态</p>
     * @param Status <p>按量计费项状态</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>按量计费项激活时间</p><p>参数格式：2025-11-28T18:10:00+08:00</p> 
     * @return ActivationDate <p>按量计费项激活时间</p><p>参数格式：2025-11-28T18:10:00+08:00</p>
     */
    public String getActivationDate() {
        return this.ActivationDate;
    }

    /**
     * Set <p>按量计费项激活时间</p><p>参数格式：2025-11-28T18:10:00+08:00</p>
     * @param ActivationDate <p>按量计费项激活时间</p><p>参数格式：2025-11-28T18:10:00+08:00</p>
     */
    public void setActivationDate(String ActivationDate) {
        this.ActivationDate = ActivationDate;
    }

    /**
     * Get <p>按量计费项失活时间</p><p>参数格式：2025-11-28T18:10:00+08:00</p> 
     * @return DeactivationDate <p>按量计费项失活时间</p><p>参数格式：2025-11-28T18:10:00+08:00</p>
     */
    public String getDeactivationDate() {
        return this.DeactivationDate;
    }

    /**
     * Set <p>按量计费项失活时间</p><p>参数格式：2025-11-28T18:10:00+08:00</p>
     * @param DeactivationDate <p>按量计费项失活时间</p><p>参数格式：2025-11-28T18:10:00+08:00</p>
     */
    public void setDeactivationDate(String DeactivationDate) {
        this.DeactivationDate = DeactivationDate;
    }

    public DosageInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DosageInfo(DosageInfo source) {
        if (source.DosageType != null) {
            this.DosageType = new String(source.DosageType);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.ActivationDate != null) {
            this.ActivationDate = new String(source.ActivationDate);
        }
        if (source.DeactivationDate != null) {
            this.DeactivationDate = new String(source.DeactivationDate);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DosageType", this.DosageType);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "ActivationDate", this.ActivationDate);
        this.setParamSimple(map, prefix + "DeactivationDate", this.DeactivationDate);

    }
}

