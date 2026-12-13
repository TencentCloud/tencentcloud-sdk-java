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

public class DescribeCaptchaAppIdInfoResponse extends AbstractModel {

    /**
    * <p>界面风格</p>
    */
    @SerializedName("SchemeColor")
    @Expose
    private String SchemeColor;

    /**
    * <p>语言</p>
    */
    @SerializedName("Language")
    @Expose
    private Long Language;

    /**
    * <p>场景</p>
    */
    @SerializedName("SceneType")
    @Expose
    private Long SceneType;

    /**
    * <p>防控风险等级</p>
    */
    @SerializedName("EvilInterceptGrade")
    @Expose
    private Long EvilInterceptGrade;

    /**
    * <p>智能验证</p>
    */
    @SerializedName("SmartVerify")
    @Expose
    private Long SmartVerify;

    /**
    * <p>智能引擎</p>
    */
    @SerializedName("SmartEngine")
    @Expose
    private Long SmartEngine;

    /**
    * <p>验证码类型</p>
    */
    @SerializedName("CapType")
    @Expose
    private Long CapType;

    /**
    * <p>应用名称</p>
    */
    @SerializedName("AppName")
    @Expose
    private String AppName;

    /**
    * <p>域名限制</p>
    */
    @SerializedName("DomainLimit")
    @Expose
    private String DomainLimit;

    /**
    * <p>邮件告警</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MailAlarm")
    @Expose
    private String [] MailAlarm;

    /**
    * <p>流量控制</p>
    */
    @SerializedName("TrafficThreshold")
    @Expose
    private Long TrafficThreshold;

    /**
    * <p>加密key</p>
    */
    @SerializedName("EncryptKey")
    @Expose
    private String EncryptKey;

    /**
    * <p>是否全屏</p>
    */
    @SerializedName("TopFullScreen")
    @Expose
    private Long TopFullScreen;

    /**
    * <p>成功返回0 其它失败</p>
    */
    @SerializedName("CaptchaCode")
    @Expose
    private Long CaptchaCode;

    /**
    * <p>返回操作信息</p>
    */
    @SerializedName("CaptchaMsg")
    @Expose
    private String CaptchaMsg;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>界面风格</p> 
     * @return SchemeColor <p>界面风格</p>
     */
    public String getSchemeColor() {
        return this.SchemeColor;
    }

    /**
     * Set <p>界面风格</p>
     * @param SchemeColor <p>界面风格</p>
     */
    public void setSchemeColor(String SchemeColor) {
        this.SchemeColor = SchemeColor;
    }

    /**
     * Get <p>语言</p> 
     * @return Language <p>语言</p>
     */
    public Long getLanguage() {
        return this.Language;
    }

    /**
     * Set <p>语言</p>
     * @param Language <p>语言</p>
     */
    public void setLanguage(Long Language) {
        this.Language = Language;
    }

    /**
     * Get <p>场景</p> 
     * @return SceneType <p>场景</p>
     */
    public Long getSceneType() {
        return this.SceneType;
    }

    /**
     * Set <p>场景</p>
     * @param SceneType <p>场景</p>
     */
    public void setSceneType(Long SceneType) {
        this.SceneType = SceneType;
    }

    /**
     * Get <p>防控风险等级</p> 
     * @return EvilInterceptGrade <p>防控风险等级</p>
     */
    public Long getEvilInterceptGrade() {
        return this.EvilInterceptGrade;
    }

    /**
     * Set <p>防控风险等级</p>
     * @param EvilInterceptGrade <p>防控风险等级</p>
     */
    public void setEvilInterceptGrade(Long EvilInterceptGrade) {
        this.EvilInterceptGrade = EvilInterceptGrade;
    }

    /**
     * Get <p>智能验证</p> 
     * @return SmartVerify <p>智能验证</p>
     */
    public Long getSmartVerify() {
        return this.SmartVerify;
    }

    /**
     * Set <p>智能验证</p>
     * @param SmartVerify <p>智能验证</p>
     */
    public void setSmartVerify(Long SmartVerify) {
        this.SmartVerify = SmartVerify;
    }

    /**
     * Get <p>智能引擎</p> 
     * @return SmartEngine <p>智能引擎</p>
     */
    public Long getSmartEngine() {
        return this.SmartEngine;
    }

    /**
     * Set <p>智能引擎</p>
     * @param SmartEngine <p>智能引擎</p>
     */
    public void setSmartEngine(Long SmartEngine) {
        this.SmartEngine = SmartEngine;
    }

    /**
     * Get <p>验证码类型</p> 
     * @return CapType <p>验证码类型</p>
     */
    public Long getCapType() {
        return this.CapType;
    }

    /**
     * Set <p>验证码类型</p>
     * @param CapType <p>验证码类型</p>
     */
    public void setCapType(Long CapType) {
        this.CapType = CapType;
    }

    /**
     * Get <p>应用名称</p> 
     * @return AppName <p>应用名称</p>
     */
    public String getAppName() {
        return this.AppName;
    }

    /**
     * Set <p>应用名称</p>
     * @param AppName <p>应用名称</p>
     */
    public void setAppName(String AppName) {
        this.AppName = AppName;
    }

    /**
     * Get <p>域名限制</p> 
     * @return DomainLimit <p>域名限制</p>
     */
    public String getDomainLimit() {
        return this.DomainLimit;
    }

    /**
     * Set <p>域名限制</p>
     * @param DomainLimit <p>域名限制</p>
     */
    public void setDomainLimit(String DomainLimit) {
        this.DomainLimit = DomainLimit;
    }

    /**
     * Get <p>邮件告警</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MailAlarm <p>邮件告警</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getMailAlarm() {
        return this.MailAlarm;
    }

    /**
     * Set <p>邮件告警</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MailAlarm <p>邮件告警</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMailAlarm(String [] MailAlarm) {
        this.MailAlarm = MailAlarm;
    }

    /**
     * Get <p>流量控制</p> 
     * @return TrafficThreshold <p>流量控制</p>
     */
    public Long getTrafficThreshold() {
        return this.TrafficThreshold;
    }

    /**
     * Set <p>流量控制</p>
     * @param TrafficThreshold <p>流量控制</p>
     */
    public void setTrafficThreshold(Long TrafficThreshold) {
        this.TrafficThreshold = TrafficThreshold;
    }

    /**
     * Get <p>加密key</p> 
     * @return EncryptKey <p>加密key</p>
     */
    public String getEncryptKey() {
        return this.EncryptKey;
    }

    /**
     * Set <p>加密key</p>
     * @param EncryptKey <p>加密key</p>
     */
    public void setEncryptKey(String EncryptKey) {
        this.EncryptKey = EncryptKey;
    }

    /**
     * Get <p>是否全屏</p> 
     * @return TopFullScreen <p>是否全屏</p>
     */
    public Long getTopFullScreen() {
        return this.TopFullScreen;
    }

    /**
     * Set <p>是否全屏</p>
     * @param TopFullScreen <p>是否全屏</p>
     */
    public void setTopFullScreen(Long TopFullScreen) {
        this.TopFullScreen = TopFullScreen;
    }

    /**
     * Get <p>成功返回0 其它失败</p> 
     * @return CaptchaCode <p>成功返回0 其它失败</p>
     */
    public Long getCaptchaCode() {
        return this.CaptchaCode;
    }

    /**
     * Set <p>成功返回0 其它失败</p>
     * @param CaptchaCode <p>成功返回0 其它失败</p>
     */
    public void setCaptchaCode(Long CaptchaCode) {
        this.CaptchaCode = CaptchaCode;
    }

    /**
     * Get <p>返回操作信息</p> 
     * @return CaptchaMsg <p>返回操作信息</p>
     */
    public String getCaptchaMsg() {
        return this.CaptchaMsg;
    }

    /**
     * Set <p>返回操作信息</p>
     * @param CaptchaMsg <p>返回操作信息</p>
     */
    public void setCaptchaMsg(String CaptchaMsg) {
        this.CaptchaMsg = CaptchaMsg;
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

    public DescribeCaptchaAppIdInfoResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeCaptchaAppIdInfoResponse(DescribeCaptchaAppIdInfoResponse source) {
        if (source.SchemeColor != null) {
            this.SchemeColor = new String(source.SchemeColor);
        }
        if (source.Language != null) {
            this.Language = new Long(source.Language);
        }
        if (source.SceneType != null) {
            this.SceneType = new Long(source.SceneType);
        }
        if (source.EvilInterceptGrade != null) {
            this.EvilInterceptGrade = new Long(source.EvilInterceptGrade);
        }
        if (source.SmartVerify != null) {
            this.SmartVerify = new Long(source.SmartVerify);
        }
        if (source.SmartEngine != null) {
            this.SmartEngine = new Long(source.SmartEngine);
        }
        if (source.CapType != null) {
            this.CapType = new Long(source.CapType);
        }
        if (source.AppName != null) {
            this.AppName = new String(source.AppName);
        }
        if (source.DomainLimit != null) {
            this.DomainLimit = new String(source.DomainLimit);
        }
        if (source.MailAlarm != null) {
            this.MailAlarm = new String[source.MailAlarm.length];
            for (int i = 0; i < source.MailAlarm.length; i++) {
                this.MailAlarm[i] = new String(source.MailAlarm[i]);
            }
        }
        if (source.TrafficThreshold != null) {
            this.TrafficThreshold = new Long(source.TrafficThreshold);
        }
        if (source.EncryptKey != null) {
            this.EncryptKey = new String(source.EncryptKey);
        }
        if (source.TopFullScreen != null) {
            this.TopFullScreen = new Long(source.TopFullScreen);
        }
        if (source.CaptchaCode != null) {
            this.CaptchaCode = new Long(source.CaptchaCode);
        }
        if (source.CaptchaMsg != null) {
            this.CaptchaMsg = new String(source.CaptchaMsg);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SchemeColor", this.SchemeColor);
        this.setParamSimple(map, prefix + "Language", this.Language);
        this.setParamSimple(map, prefix + "SceneType", this.SceneType);
        this.setParamSimple(map, prefix + "EvilInterceptGrade", this.EvilInterceptGrade);
        this.setParamSimple(map, prefix + "SmartVerify", this.SmartVerify);
        this.setParamSimple(map, prefix + "SmartEngine", this.SmartEngine);
        this.setParamSimple(map, prefix + "CapType", this.CapType);
        this.setParamSimple(map, prefix + "AppName", this.AppName);
        this.setParamSimple(map, prefix + "DomainLimit", this.DomainLimit);
        this.setParamArraySimple(map, prefix + "MailAlarm.", this.MailAlarm);
        this.setParamSimple(map, prefix + "TrafficThreshold", this.TrafficThreshold);
        this.setParamSimple(map, prefix + "EncryptKey", this.EncryptKey);
        this.setParamSimple(map, prefix + "TopFullScreen", this.TopFullScreen);
        this.setParamSimple(map, prefix + "CaptchaCode", this.CaptchaCode);
        this.setParamSimple(map, prefix + "CaptchaMsg", this.CaptchaMsg);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

