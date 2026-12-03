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
package com.tencentcloudapi.mna.v20210119.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class GetHardwareInfoResponse extends AbstractModel {

    /**
    * <p>license授权有效期<br>0：月度授权<br>1：永久授权<br>-1：未知</p>
    */
    @SerializedName("LicensePayMode")
    @Expose
    private Long LicensePayMode;

    /**
    * <p>付费方 0：客户付费 1：厂商付费</p>
    */
    @SerializedName("Payer")
    @Expose
    private Long Payer;

    /**
    * <p>硬件序列号</p>
    */
    @SerializedName("SN")
    @Expose
    private String SN;

    /**
    * <p>厂商名称</p>
    */
    @SerializedName("Vendor")
    @Expose
    private String Vendor;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>license授权有效期<br>0：月度授权<br>1：永久授权<br>-1：未知</p> 
     * @return LicensePayMode <p>license授权有效期<br>0：月度授权<br>1：永久授权<br>-1：未知</p>
     */
    public Long getLicensePayMode() {
        return this.LicensePayMode;
    }

    /**
     * Set <p>license授权有效期<br>0：月度授权<br>1：永久授权<br>-1：未知</p>
     * @param LicensePayMode <p>license授权有效期<br>0：月度授权<br>1：永久授权<br>-1：未知</p>
     */
    public void setLicensePayMode(Long LicensePayMode) {
        this.LicensePayMode = LicensePayMode;
    }

    /**
     * Get <p>付费方 0：客户付费 1：厂商付费</p> 
     * @return Payer <p>付费方 0：客户付费 1：厂商付费</p>
     */
    public Long getPayer() {
        return this.Payer;
    }

    /**
     * Set <p>付费方 0：客户付费 1：厂商付费</p>
     * @param Payer <p>付费方 0：客户付费 1：厂商付费</p>
     */
    public void setPayer(Long Payer) {
        this.Payer = Payer;
    }

    /**
     * Get <p>硬件序列号</p> 
     * @return SN <p>硬件序列号</p>
     */
    public String getSN() {
        return this.SN;
    }

    /**
     * Set <p>硬件序列号</p>
     * @param SN <p>硬件序列号</p>
     */
    public void setSN(String SN) {
        this.SN = SN;
    }

    /**
     * Get <p>厂商名称</p> 
     * @return Vendor <p>厂商名称</p>
     */
    public String getVendor() {
        return this.Vendor;
    }

    /**
     * Set <p>厂商名称</p>
     * @param Vendor <p>厂商名称</p>
     */
    public void setVendor(String Vendor) {
        this.Vendor = Vendor;
    }

    /**
     * Get 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。 
     * @return RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     * @param RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    public GetHardwareInfoResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GetHardwareInfoResponse(GetHardwareInfoResponse source) {
        if (source.LicensePayMode != null) {
            this.LicensePayMode = new Long(source.LicensePayMode);
        }
        if (source.Payer != null) {
            this.Payer = new Long(source.Payer);
        }
        if (source.SN != null) {
            this.SN = new String(source.SN);
        }
        if (source.Vendor != null) {
            this.Vendor = new String(source.Vendor);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "LicensePayMode", this.LicensePayMode);
        this.setParamSimple(map, prefix + "Payer", this.Payer);
        this.setParamSimple(map, prefix + "SN", this.SN);
        this.setParamSimple(map, prefix + "Vendor", this.Vendor);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

