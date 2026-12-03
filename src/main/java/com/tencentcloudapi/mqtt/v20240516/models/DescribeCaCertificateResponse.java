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
package com.tencentcloudapi.mqtt.v20240516.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeCaCertificateResponse extends AbstractModel {

    /**
    * <p>创建时间，毫秒级时间戳 。</p>
    */
    @SerializedName("CreatedTime")
    @Expose
    private Long CreatedTime;

    /**
    * <p>上次更新时间，毫秒级时间戳 。</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private Long UpdateTime;

    /**
    * <p>失效日期，毫秒级时间戳 。</p>
    */
    @SerializedName("NotAfterTime")
    @Expose
    private Long NotAfterTime;

    /**
    * <p>上次激活时间，毫秒级时间戳 。</p>
    */
    @SerializedName("LastActivationTime")
    @Expose
    private Long LastActivationTime;

    /**
    * <p>上次吊销时间，毫秒级时间戳 。</p>
    */
    @SerializedName("LastInactivationTime")
    @Expose
    private Long LastInactivationTime;

    /**
    * <p>CA证书状态<br> ACTIVE：激活<br>INACTIVE：未激活</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>CA证书ID号</p>
    */
    @SerializedName("CaSn")
    @Expose
    private String CaSn;

    /**
    * <p>证书的CN（Common Name），证书中用于标识主体的名称，通常是域名或组织名称</p>
    */
    @SerializedName("CaCn")
    @Expose
    private String CaCn;

    /**
    * <p>证书内容</p>
    */
    @SerializedName("CaCertificate")
    @Expose
    private String CaCertificate;

    /**
    * <p>证书格式，当仅支持PEM格式</p>
    */
    @SerializedName("Format")
    @Expose
    private String Format;

    /**
    * <p>Ca证书颁发者CN</p>
    */
    @SerializedName("CaIssuerCn")
    @Expose
    private String CaIssuerCn;

    /**
    * <p>生效开始时间，毫秒级时间戳 。</p>
    */
    @SerializedName("NotBeforeTime")
    @Expose
    private Long NotBeforeTime;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>创建时间，毫秒级时间戳 。</p> 
     * @return CreatedTime <p>创建时间，毫秒级时间戳 。</p>
     */
    public Long getCreatedTime() {
        return this.CreatedTime;
    }

    /**
     * Set <p>创建时间，毫秒级时间戳 。</p>
     * @param CreatedTime <p>创建时间，毫秒级时间戳 。</p>
     */
    public void setCreatedTime(Long CreatedTime) {
        this.CreatedTime = CreatedTime;
    }

    /**
     * Get <p>上次更新时间，毫秒级时间戳 。</p> 
     * @return UpdateTime <p>上次更新时间，毫秒级时间戳 。</p>
     */
    public Long getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>上次更新时间，毫秒级时间戳 。</p>
     * @param UpdateTime <p>上次更新时间，毫秒级时间戳 。</p>
     */
    public void setUpdateTime(Long UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>失效日期，毫秒级时间戳 。</p> 
     * @return NotAfterTime <p>失效日期，毫秒级时间戳 。</p>
     */
    public Long getNotAfterTime() {
        return this.NotAfterTime;
    }

    /**
     * Set <p>失效日期，毫秒级时间戳 。</p>
     * @param NotAfterTime <p>失效日期，毫秒级时间戳 。</p>
     */
    public void setNotAfterTime(Long NotAfterTime) {
        this.NotAfterTime = NotAfterTime;
    }

    /**
     * Get <p>上次激活时间，毫秒级时间戳 。</p> 
     * @return LastActivationTime <p>上次激活时间，毫秒级时间戳 。</p>
     */
    public Long getLastActivationTime() {
        return this.LastActivationTime;
    }

    /**
     * Set <p>上次激活时间，毫秒级时间戳 。</p>
     * @param LastActivationTime <p>上次激活时间，毫秒级时间戳 。</p>
     */
    public void setLastActivationTime(Long LastActivationTime) {
        this.LastActivationTime = LastActivationTime;
    }

    /**
     * Get <p>上次吊销时间，毫秒级时间戳 。</p> 
     * @return LastInactivationTime <p>上次吊销时间，毫秒级时间戳 。</p>
     */
    public Long getLastInactivationTime() {
        return this.LastInactivationTime;
    }

    /**
     * Set <p>上次吊销时间，毫秒级时间戳 。</p>
     * @param LastInactivationTime <p>上次吊销时间，毫秒级时间戳 。</p>
     */
    public void setLastInactivationTime(Long LastInactivationTime) {
        this.LastInactivationTime = LastInactivationTime;
    }

    /**
     * Get <p>CA证书状态<br> ACTIVE：激活<br>INACTIVE：未激活</p> 
     * @return Status <p>CA证书状态<br> ACTIVE：激活<br>INACTIVE：未激活</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>CA证书状态<br> ACTIVE：激活<br>INACTIVE：未激活</p>
     * @param Status <p>CA证书状态<br> ACTIVE：激活<br>INACTIVE：未激活</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>CA证书ID号</p> 
     * @return CaSn <p>CA证书ID号</p>
     */
    public String getCaSn() {
        return this.CaSn;
    }

    /**
     * Set <p>CA证书ID号</p>
     * @param CaSn <p>CA证书ID号</p>
     */
    public void setCaSn(String CaSn) {
        this.CaSn = CaSn;
    }

    /**
     * Get <p>证书的CN（Common Name），证书中用于标识主体的名称，通常是域名或组织名称</p> 
     * @return CaCn <p>证书的CN（Common Name），证书中用于标识主体的名称，通常是域名或组织名称</p>
     */
    public String getCaCn() {
        return this.CaCn;
    }

    /**
     * Set <p>证书的CN（Common Name），证书中用于标识主体的名称，通常是域名或组织名称</p>
     * @param CaCn <p>证书的CN（Common Name），证书中用于标识主体的名称，通常是域名或组织名称</p>
     */
    public void setCaCn(String CaCn) {
        this.CaCn = CaCn;
    }

    /**
     * Get <p>证书内容</p> 
     * @return CaCertificate <p>证书内容</p>
     */
    public String getCaCertificate() {
        return this.CaCertificate;
    }

    /**
     * Set <p>证书内容</p>
     * @param CaCertificate <p>证书内容</p>
     */
    public void setCaCertificate(String CaCertificate) {
        this.CaCertificate = CaCertificate;
    }

    /**
     * Get <p>证书格式，当仅支持PEM格式</p> 
     * @return Format <p>证书格式，当仅支持PEM格式</p>
     */
    public String getFormat() {
        return this.Format;
    }

    /**
     * Set <p>证书格式，当仅支持PEM格式</p>
     * @param Format <p>证书格式，当仅支持PEM格式</p>
     */
    public void setFormat(String Format) {
        this.Format = Format;
    }

    /**
     * Get <p>Ca证书颁发者CN</p> 
     * @return CaIssuerCn <p>Ca证书颁发者CN</p>
     */
    public String getCaIssuerCn() {
        return this.CaIssuerCn;
    }

    /**
     * Set <p>Ca证书颁发者CN</p>
     * @param CaIssuerCn <p>Ca证书颁发者CN</p>
     */
    public void setCaIssuerCn(String CaIssuerCn) {
        this.CaIssuerCn = CaIssuerCn;
    }

    /**
     * Get <p>生效开始时间，毫秒级时间戳 。</p> 
     * @return NotBeforeTime <p>生效开始时间，毫秒级时间戳 。</p>
     */
    public Long getNotBeforeTime() {
        return this.NotBeforeTime;
    }

    /**
     * Set <p>生效开始时间，毫秒级时间戳 。</p>
     * @param NotBeforeTime <p>生效开始时间，毫秒级时间戳 。</p>
     */
    public void setNotBeforeTime(Long NotBeforeTime) {
        this.NotBeforeTime = NotBeforeTime;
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

    public DescribeCaCertificateResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeCaCertificateResponse(DescribeCaCertificateResponse source) {
        if (source.CreatedTime != null) {
            this.CreatedTime = new Long(source.CreatedTime);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new Long(source.UpdateTime);
        }
        if (source.NotAfterTime != null) {
            this.NotAfterTime = new Long(source.NotAfterTime);
        }
        if (source.LastActivationTime != null) {
            this.LastActivationTime = new Long(source.LastActivationTime);
        }
        if (source.LastInactivationTime != null) {
            this.LastInactivationTime = new Long(source.LastInactivationTime);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.CaSn != null) {
            this.CaSn = new String(source.CaSn);
        }
        if (source.CaCn != null) {
            this.CaCn = new String(source.CaCn);
        }
        if (source.CaCertificate != null) {
            this.CaCertificate = new String(source.CaCertificate);
        }
        if (source.Format != null) {
            this.Format = new String(source.Format);
        }
        if (source.CaIssuerCn != null) {
            this.CaIssuerCn = new String(source.CaIssuerCn);
        }
        if (source.NotBeforeTime != null) {
            this.NotBeforeTime = new Long(source.NotBeforeTime);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CreatedTime", this.CreatedTime);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "NotAfterTime", this.NotAfterTime);
        this.setParamSimple(map, prefix + "LastActivationTime", this.LastActivationTime);
        this.setParamSimple(map, prefix + "LastInactivationTime", this.LastInactivationTime);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "CaSn", this.CaSn);
        this.setParamSimple(map, prefix + "CaCn", this.CaCn);
        this.setParamSimple(map, prefix + "CaCertificate", this.CaCertificate);
        this.setParamSimple(map, prefix + "Format", this.Format);
        this.setParamSimple(map, prefix + "CaIssuerCn", this.CaIssuerCn);
        this.setParamSimple(map, prefix + "NotBeforeTime", this.NotBeforeTime);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

