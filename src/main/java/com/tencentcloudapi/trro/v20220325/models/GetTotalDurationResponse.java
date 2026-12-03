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
package com.tencentcloudapi.trro.v20220325.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class GetTotalDurationResponse extends AbstractModel {

    /**
    * <p>语音:min</p>
    */
    @SerializedName("Voice")
    @Expose
    private Long Voice;

    /**
    * <p>标清:min</p>
    */
    @SerializedName("SD")
    @Expose
    private Long SD;

    /**
    * <p>高清:min</p>
    */
    @SerializedName("HD")
    @Expose
    private Long HD;

    /**
    * <p>超高清:min</p>
    */
    @SerializedName("FHD")
    @Expose
    private Long FHD;

    /**
    * <p>2k:min</p>
    */
    @SerializedName("TwoK")
    @Expose
    private Long TwoK;

    /**
    * <p>4k:min</p>
    */
    @SerializedName("FourK")
    @Expose
    private Long FourK;

    /**
    * <p>在线时长:min</p>
    */
    @SerializedName("Online")
    @Expose
    private Long Online;

    /**
    * <p>多网标清:min</p>
    */
    @SerializedName("MultiSD")
    @Expose
    private Long MultiSD;

    /**
    * <p>多网高清:min</p>
    */
    @SerializedName("MultiHD")
    @Expose
    private Long MultiHD;

    /**
    * <p>多网超高清:min</p>
    */
    @SerializedName("MultiFHD")
    @Expose
    private Long MultiFHD;

    /**
    * <p>多网2k:min</p>
    */
    @SerializedName("MultiTwoK")
    @Expose
    private Long MultiTwoK;

    /**
    * <p>多网4k:min</p>
    */
    @SerializedName("MultiFourK")
    @Expose
    private Long MultiFourK;

    /**
    * <p>多网在线时长:min</p>
    */
    @SerializedName("MultiOnline")
    @Expose
    private Long MultiOnline;

    /**
    * <p>总抵扣时长:min</p>
    */
    @SerializedName("DeductDuration")
    @Expose
    private Long DeductDuration;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>语音:min</p> 
     * @return Voice <p>语音:min</p>
     */
    public Long getVoice() {
        return this.Voice;
    }

    /**
     * Set <p>语音:min</p>
     * @param Voice <p>语音:min</p>
     */
    public void setVoice(Long Voice) {
        this.Voice = Voice;
    }

    /**
     * Get <p>标清:min</p> 
     * @return SD <p>标清:min</p>
     */
    public Long getSD() {
        return this.SD;
    }

    /**
     * Set <p>标清:min</p>
     * @param SD <p>标清:min</p>
     */
    public void setSD(Long SD) {
        this.SD = SD;
    }

    /**
     * Get <p>高清:min</p> 
     * @return HD <p>高清:min</p>
     */
    public Long getHD() {
        return this.HD;
    }

    /**
     * Set <p>高清:min</p>
     * @param HD <p>高清:min</p>
     */
    public void setHD(Long HD) {
        this.HD = HD;
    }

    /**
     * Get <p>超高清:min</p> 
     * @return FHD <p>超高清:min</p>
     */
    public Long getFHD() {
        return this.FHD;
    }

    /**
     * Set <p>超高清:min</p>
     * @param FHD <p>超高清:min</p>
     */
    public void setFHD(Long FHD) {
        this.FHD = FHD;
    }

    /**
     * Get <p>2k:min</p> 
     * @return TwoK <p>2k:min</p>
     */
    public Long getTwoK() {
        return this.TwoK;
    }

    /**
     * Set <p>2k:min</p>
     * @param TwoK <p>2k:min</p>
     */
    public void setTwoK(Long TwoK) {
        this.TwoK = TwoK;
    }

    /**
     * Get <p>4k:min</p> 
     * @return FourK <p>4k:min</p>
     */
    public Long getFourK() {
        return this.FourK;
    }

    /**
     * Set <p>4k:min</p>
     * @param FourK <p>4k:min</p>
     */
    public void setFourK(Long FourK) {
        this.FourK = FourK;
    }

    /**
     * Get <p>在线时长:min</p> 
     * @return Online <p>在线时长:min</p>
     */
    public Long getOnline() {
        return this.Online;
    }

    /**
     * Set <p>在线时长:min</p>
     * @param Online <p>在线时长:min</p>
     */
    public void setOnline(Long Online) {
        this.Online = Online;
    }

    /**
     * Get <p>多网标清:min</p> 
     * @return MultiSD <p>多网标清:min</p>
     */
    public Long getMultiSD() {
        return this.MultiSD;
    }

    /**
     * Set <p>多网标清:min</p>
     * @param MultiSD <p>多网标清:min</p>
     */
    public void setMultiSD(Long MultiSD) {
        this.MultiSD = MultiSD;
    }

    /**
     * Get <p>多网高清:min</p> 
     * @return MultiHD <p>多网高清:min</p>
     */
    public Long getMultiHD() {
        return this.MultiHD;
    }

    /**
     * Set <p>多网高清:min</p>
     * @param MultiHD <p>多网高清:min</p>
     */
    public void setMultiHD(Long MultiHD) {
        this.MultiHD = MultiHD;
    }

    /**
     * Get <p>多网超高清:min</p> 
     * @return MultiFHD <p>多网超高清:min</p>
     */
    public Long getMultiFHD() {
        return this.MultiFHD;
    }

    /**
     * Set <p>多网超高清:min</p>
     * @param MultiFHD <p>多网超高清:min</p>
     */
    public void setMultiFHD(Long MultiFHD) {
        this.MultiFHD = MultiFHD;
    }

    /**
     * Get <p>多网2k:min</p> 
     * @return MultiTwoK <p>多网2k:min</p>
     */
    public Long getMultiTwoK() {
        return this.MultiTwoK;
    }

    /**
     * Set <p>多网2k:min</p>
     * @param MultiTwoK <p>多网2k:min</p>
     */
    public void setMultiTwoK(Long MultiTwoK) {
        this.MultiTwoK = MultiTwoK;
    }

    /**
     * Get <p>多网4k:min</p> 
     * @return MultiFourK <p>多网4k:min</p>
     */
    public Long getMultiFourK() {
        return this.MultiFourK;
    }

    /**
     * Set <p>多网4k:min</p>
     * @param MultiFourK <p>多网4k:min</p>
     */
    public void setMultiFourK(Long MultiFourK) {
        this.MultiFourK = MultiFourK;
    }

    /**
     * Get <p>多网在线时长:min</p> 
     * @return MultiOnline <p>多网在线时长:min</p>
     */
    public Long getMultiOnline() {
        return this.MultiOnline;
    }

    /**
     * Set <p>多网在线时长:min</p>
     * @param MultiOnline <p>多网在线时长:min</p>
     */
    public void setMultiOnline(Long MultiOnline) {
        this.MultiOnline = MultiOnline;
    }

    /**
     * Get <p>总抵扣时长:min</p> 
     * @return DeductDuration <p>总抵扣时长:min</p>
     */
    public Long getDeductDuration() {
        return this.DeductDuration;
    }

    /**
     * Set <p>总抵扣时长:min</p>
     * @param DeductDuration <p>总抵扣时长:min</p>
     */
    public void setDeductDuration(Long DeductDuration) {
        this.DeductDuration = DeductDuration;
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

    public GetTotalDurationResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GetTotalDurationResponse(GetTotalDurationResponse source) {
        if (source.Voice != null) {
            this.Voice = new Long(source.Voice);
        }
        if (source.SD != null) {
            this.SD = new Long(source.SD);
        }
        if (source.HD != null) {
            this.HD = new Long(source.HD);
        }
        if (source.FHD != null) {
            this.FHD = new Long(source.FHD);
        }
        if (source.TwoK != null) {
            this.TwoK = new Long(source.TwoK);
        }
        if (source.FourK != null) {
            this.FourK = new Long(source.FourK);
        }
        if (source.Online != null) {
            this.Online = new Long(source.Online);
        }
        if (source.MultiSD != null) {
            this.MultiSD = new Long(source.MultiSD);
        }
        if (source.MultiHD != null) {
            this.MultiHD = new Long(source.MultiHD);
        }
        if (source.MultiFHD != null) {
            this.MultiFHD = new Long(source.MultiFHD);
        }
        if (source.MultiTwoK != null) {
            this.MultiTwoK = new Long(source.MultiTwoK);
        }
        if (source.MultiFourK != null) {
            this.MultiFourK = new Long(source.MultiFourK);
        }
        if (source.MultiOnline != null) {
            this.MultiOnline = new Long(source.MultiOnline);
        }
        if (source.DeductDuration != null) {
            this.DeductDuration = new Long(source.DeductDuration);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Voice", this.Voice);
        this.setParamSimple(map, prefix + "SD", this.SD);
        this.setParamSimple(map, prefix + "HD", this.HD);
        this.setParamSimple(map, prefix + "FHD", this.FHD);
        this.setParamSimple(map, prefix + "TwoK", this.TwoK);
        this.setParamSimple(map, prefix + "FourK", this.FourK);
        this.setParamSimple(map, prefix + "Online", this.Online);
        this.setParamSimple(map, prefix + "MultiSD", this.MultiSD);
        this.setParamSimple(map, prefix + "MultiHD", this.MultiHD);
        this.setParamSimple(map, prefix + "MultiFHD", this.MultiFHD);
        this.setParamSimple(map, prefix + "MultiTwoK", this.MultiTwoK);
        this.setParamSimple(map, prefix + "MultiFourK", this.MultiFourK);
        this.setParamSimple(map, prefix + "MultiOnline", this.MultiOnline);
        this.setParamSimple(map, prefix + "DeductDuration", this.DeductDuration);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

