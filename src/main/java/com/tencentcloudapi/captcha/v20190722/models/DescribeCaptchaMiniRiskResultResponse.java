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
package com.tencentcloudapi.captcha.v20190722.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeCaptchaMiniRiskResultResponse extends AbstractModel {

    /**
    * <p>1 ticket verification succeeded 票据验证成功<br>7 CaptchaAppId does not match 票据与验证码应用APPID不匹配<br>8 ticket expired 票据超时<br>10 ticket format error 票据格式不正确<br>15 ticket decryption failed 票据解密失败<br>16 CaptchaAppId wrong format 检查验证码应用APPID错误<br>21 ticket error 票据验证错误<br>25 bad visitor 策略拦截<br>26 system internal error 系统内部错误<br>100 param err 参数校验错误</p>
    */
    @SerializedName("CaptchaCode")
    @Expose
    private Long CaptchaCode;

    /**
    * <p>状态描述及验证错误信息<br>注意：此字段可能返回 null，表示取不到有效值。</p>
    */
    @SerializedName("CaptchaMsg")
    @Expose
    private String CaptchaMsg;

    /**
    * <p>拦截策略返回信息<br>注意：此字段可能返回 null，表示取不到有效值。</p>
    */
    @SerializedName("ManageMarketingRiskValue")
    @Expose
    private OutputManageMarketingRiskValue ManageMarketingRiskValue;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>1 ticket verification succeeded 票据验证成功<br>7 CaptchaAppId does not match 票据与验证码应用APPID不匹配<br>8 ticket expired 票据超时<br>10 ticket format error 票据格式不正确<br>15 ticket decryption failed 票据解密失败<br>16 CaptchaAppId wrong format 检查验证码应用APPID错误<br>21 ticket error 票据验证错误<br>25 bad visitor 策略拦截<br>26 system internal error 系统内部错误<br>100 param err 参数校验错误</p> 
     * @return CaptchaCode <p>1 ticket verification succeeded 票据验证成功<br>7 CaptchaAppId does not match 票据与验证码应用APPID不匹配<br>8 ticket expired 票据超时<br>10 ticket format error 票据格式不正确<br>15 ticket decryption failed 票据解密失败<br>16 CaptchaAppId wrong format 检查验证码应用APPID错误<br>21 ticket error 票据验证错误<br>25 bad visitor 策略拦截<br>26 system internal error 系统内部错误<br>100 param err 参数校验错误</p>
     */
    public Long getCaptchaCode() {
        return this.CaptchaCode;
    }

    /**
     * Set <p>1 ticket verification succeeded 票据验证成功<br>7 CaptchaAppId does not match 票据与验证码应用APPID不匹配<br>8 ticket expired 票据超时<br>10 ticket format error 票据格式不正确<br>15 ticket decryption failed 票据解密失败<br>16 CaptchaAppId wrong format 检查验证码应用APPID错误<br>21 ticket error 票据验证错误<br>25 bad visitor 策略拦截<br>26 system internal error 系统内部错误<br>100 param err 参数校验错误</p>
     * @param CaptchaCode <p>1 ticket verification succeeded 票据验证成功<br>7 CaptchaAppId does not match 票据与验证码应用APPID不匹配<br>8 ticket expired 票据超时<br>10 ticket format error 票据格式不正确<br>15 ticket decryption failed 票据解密失败<br>16 CaptchaAppId wrong format 检查验证码应用APPID错误<br>21 ticket error 票据验证错误<br>25 bad visitor 策略拦截<br>26 system internal error 系统内部错误<br>100 param err 参数校验错误</p>
     */
    public void setCaptchaCode(Long CaptchaCode) {
        this.CaptchaCode = CaptchaCode;
    }

    /**
     * Get <p>状态描述及验证错误信息<br>注意：此字段可能返回 null，表示取不到有效值。</p> 
     * @return CaptchaMsg <p>状态描述及验证错误信息<br>注意：此字段可能返回 null，表示取不到有效值。</p>
     */
    public String getCaptchaMsg() {
        return this.CaptchaMsg;
    }

    /**
     * Set <p>状态描述及验证错误信息<br>注意：此字段可能返回 null，表示取不到有效值。</p>
     * @param CaptchaMsg <p>状态描述及验证错误信息<br>注意：此字段可能返回 null，表示取不到有效值。</p>
     */
    public void setCaptchaMsg(String CaptchaMsg) {
        this.CaptchaMsg = CaptchaMsg;
    }

    /**
     * Get <p>拦截策略返回信息<br>注意：此字段可能返回 null，表示取不到有效值。</p> 
     * @return ManageMarketingRiskValue <p>拦截策略返回信息<br>注意：此字段可能返回 null，表示取不到有效值。</p>
     */
    public OutputManageMarketingRiskValue getManageMarketingRiskValue() {
        return this.ManageMarketingRiskValue;
    }

    /**
     * Set <p>拦截策略返回信息<br>注意：此字段可能返回 null，表示取不到有效值。</p>
     * @param ManageMarketingRiskValue <p>拦截策略返回信息<br>注意：此字段可能返回 null，表示取不到有效值。</p>
     */
    public void setManageMarketingRiskValue(OutputManageMarketingRiskValue ManageMarketingRiskValue) {
        this.ManageMarketingRiskValue = ManageMarketingRiskValue;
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

    public DescribeCaptchaMiniRiskResultResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeCaptchaMiniRiskResultResponse(DescribeCaptchaMiniRiskResultResponse source) {
        if (source.CaptchaCode != null) {
            this.CaptchaCode = new Long(source.CaptchaCode);
        }
        if (source.CaptchaMsg != null) {
            this.CaptchaMsg = new String(source.CaptchaMsg);
        }
        if (source.ManageMarketingRiskValue != null) {
            this.ManageMarketingRiskValue = new OutputManageMarketingRiskValue(source.ManageMarketingRiskValue);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CaptchaCode", this.CaptchaCode);
        this.setParamSimple(map, prefix + "CaptchaMsg", this.CaptchaMsg);
        this.setParamObj(map, prefix + "ManageMarketingRiskValue.", this.ManageMarketingRiskValue);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

