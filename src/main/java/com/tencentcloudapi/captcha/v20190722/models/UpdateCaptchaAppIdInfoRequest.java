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

public class UpdateCaptchaAppIdInfoRequest extends AbstractModel {

    /**
    * <p>验证码应用ID</p>
    */
    @SerializedName("CaptchaAppId")
    @Expose
    private Long CaptchaAppId;

    /**
    * <p>应用名</p>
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
    * <p>场景类型</p>
    */
    @SerializedName("SceneType")
    @Expose
    private Long SceneType;

    /**
    * <p>验证码类型</p>
    */
    @SerializedName("CapType")
    @Expose
    private Long CapType;

    /**
    * <p>风险级别</p>
    */
    @SerializedName("EvilInterceptGrade")
    @Expose
    private Long EvilInterceptGrade;

    /**
    * <p>智能检测</p>
    */
    @SerializedName("SmartVerify")
    @Expose
    private Long SmartVerify;

    /**
    * <p>开启智能引擎</p>
    */
    @SerializedName("SmartEngine")
    @Expose
    private Long SmartEngine;

    /**
    * <p>web风格</p>
    */
    @SerializedName("SchemeColor")
    @Expose
    private String SchemeColor;

    /**
    * <p>语言</p>
    */
    @SerializedName("CaptchaLanguage")
    @Expose
    private Long CaptchaLanguage;

    /**
    * <p>告警邮箱</p>
    */
    @SerializedName("MailAlarm")
    @Expose
    private String MailAlarm;

    /**
    * <p>是否全屏</p>
    */
    @SerializedName("TopFullScreen")
    @Expose
    private Long TopFullScreen;

    /**
    * <p>流量限制</p>
    */
    @SerializedName("TrafficThreshold")
    @Expose
    private Long TrafficThreshold;

    /**
     * Get <p>验证码应用ID</p> 
     * @return CaptchaAppId <p>验证码应用ID</p>
     */
    public Long getCaptchaAppId() {
        return this.CaptchaAppId;
    }

    /**
     * Set <p>验证码应用ID</p>
     * @param CaptchaAppId <p>验证码应用ID</p>
     */
    public void setCaptchaAppId(Long CaptchaAppId) {
        this.CaptchaAppId = CaptchaAppId;
    }

    /**
     * Get <p>应用名</p> 
     * @return AppName <p>应用名</p>
     */
    public String getAppName() {
        return this.AppName;
    }

    /**
     * Set <p>应用名</p>
     * @param AppName <p>应用名</p>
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
     * Get <p>场景类型</p> 
     * @return SceneType <p>场景类型</p>
     */
    public Long getSceneType() {
        return this.SceneType;
    }

    /**
     * Set <p>场景类型</p>
     * @param SceneType <p>场景类型</p>
     */
    public void setSceneType(Long SceneType) {
        this.SceneType = SceneType;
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
     * Get <p>风险级别</p> 
     * @return EvilInterceptGrade <p>风险级别</p>
     */
    public Long getEvilInterceptGrade() {
        return this.EvilInterceptGrade;
    }

    /**
     * Set <p>风险级别</p>
     * @param EvilInterceptGrade <p>风险级别</p>
     */
    public void setEvilInterceptGrade(Long EvilInterceptGrade) {
        this.EvilInterceptGrade = EvilInterceptGrade;
    }

    /**
     * Get <p>智能检测</p> 
     * @return SmartVerify <p>智能检测</p>
     */
    public Long getSmartVerify() {
        return this.SmartVerify;
    }

    /**
     * Set <p>智能检测</p>
     * @param SmartVerify <p>智能检测</p>
     */
    public void setSmartVerify(Long SmartVerify) {
        this.SmartVerify = SmartVerify;
    }

    /**
     * Get <p>开启智能引擎</p> 
     * @return SmartEngine <p>开启智能引擎</p>
     */
    public Long getSmartEngine() {
        return this.SmartEngine;
    }

    /**
     * Set <p>开启智能引擎</p>
     * @param SmartEngine <p>开启智能引擎</p>
     */
    public void setSmartEngine(Long SmartEngine) {
        this.SmartEngine = SmartEngine;
    }

    /**
     * Get <p>web风格</p> 
     * @return SchemeColor <p>web风格</p>
     */
    public String getSchemeColor() {
        return this.SchemeColor;
    }

    /**
     * Set <p>web风格</p>
     * @param SchemeColor <p>web风格</p>
     */
    public void setSchemeColor(String SchemeColor) {
        this.SchemeColor = SchemeColor;
    }

    /**
     * Get <p>语言</p> 
     * @return CaptchaLanguage <p>语言</p>
     */
    public Long getCaptchaLanguage() {
        return this.CaptchaLanguage;
    }

    /**
     * Set <p>语言</p>
     * @param CaptchaLanguage <p>语言</p>
     */
    public void setCaptchaLanguage(Long CaptchaLanguage) {
        this.CaptchaLanguage = CaptchaLanguage;
    }

    /**
     * Get <p>告警邮箱</p> 
     * @return MailAlarm <p>告警邮箱</p>
     */
    public String getMailAlarm() {
        return this.MailAlarm;
    }

    /**
     * Set <p>告警邮箱</p>
     * @param MailAlarm <p>告警邮箱</p>
     */
    public void setMailAlarm(String MailAlarm) {
        this.MailAlarm = MailAlarm;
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
     * Get <p>流量限制</p> 
     * @return TrafficThreshold <p>流量限制</p>
     */
    public Long getTrafficThreshold() {
        return this.TrafficThreshold;
    }

    /**
     * Set <p>流量限制</p>
     * @param TrafficThreshold <p>流量限制</p>
     */
    public void setTrafficThreshold(Long TrafficThreshold) {
        this.TrafficThreshold = TrafficThreshold;
    }

    public UpdateCaptchaAppIdInfoRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateCaptchaAppIdInfoRequest(UpdateCaptchaAppIdInfoRequest source) {
        if (source.CaptchaAppId != null) {
            this.CaptchaAppId = new Long(source.CaptchaAppId);
        }
        if (source.AppName != null) {
            this.AppName = new String(source.AppName);
        }
        if (source.DomainLimit != null) {
            this.DomainLimit = new String(source.DomainLimit);
        }
        if (source.SceneType != null) {
            this.SceneType = new Long(source.SceneType);
        }
        if (source.CapType != null) {
            this.CapType = new Long(source.CapType);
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
        if (source.SchemeColor != null) {
            this.SchemeColor = new String(source.SchemeColor);
        }
        if (source.CaptchaLanguage != null) {
            this.CaptchaLanguage = new Long(source.CaptchaLanguage);
        }
        if (source.MailAlarm != null) {
            this.MailAlarm = new String(source.MailAlarm);
        }
        if (source.TopFullScreen != null) {
            this.TopFullScreen = new Long(source.TopFullScreen);
        }
        if (source.TrafficThreshold != null) {
            this.TrafficThreshold = new Long(source.TrafficThreshold);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CaptchaAppId", this.CaptchaAppId);
        this.setParamSimple(map, prefix + "AppName", this.AppName);
        this.setParamSimple(map, prefix + "DomainLimit", this.DomainLimit);
        this.setParamSimple(map, prefix + "SceneType", this.SceneType);
        this.setParamSimple(map, prefix + "CapType", this.CapType);
        this.setParamSimple(map, prefix + "EvilInterceptGrade", this.EvilInterceptGrade);
        this.setParamSimple(map, prefix + "SmartVerify", this.SmartVerify);
        this.setParamSimple(map, prefix + "SmartEngine", this.SmartEngine);
        this.setParamSimple(map, prefix + "SchemeColor", this.SchemeColor);
        this.setParamSimple(map, prefix + "CaptchaLanguage", this.CaptchaLanguage);
        this.setParamSimple(map, prefix + "MailAlarm", this.MailAlarm);
        this.setParamSimple(map, prefix + "TopFullScreen", this.TopFullScreen);
        this.setParamSimple(map, prefix + "TrafficThreshold", this.TrafficThreshold);

    }
}

