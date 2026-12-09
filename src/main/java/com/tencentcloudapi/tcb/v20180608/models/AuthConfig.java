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
package com.tencentcloudapi.tcb.v20180608.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AuthConfig extends AbstractModel {

    /**
    * <p>启用自定义OAuth Provider</p>
    */
    @SerializedName("CustomOauthEnabled")
    @Expose
    private Boolean CustomOauthEnabled;

    /**
    * <p>关闭注册</p>
    */
    @SerializedName("DisableSignup")
    @Expose
    private Boolean DisableSignup;

    /**
    * <p>允许匿名用户</p>
    */
    @SerializedName("ExternalAnonymousUsersEnabled")
    @Expose
    private Boolean ExternalAnonymousUsersEnabled;

    /**
    * <p>Apple 附加client id。<br>在主 Client ID 之外，追加该 provider 可接受的其他 Client ID，用于 id_token 的 aud 校验白名单。仅 grant_type=id_token 登录（原生 SDK 登录）；授权码流程只用主 Client ID。<br>使用场景：<br>Apple 的 Web 登录用 Services ID，iOS/macOS 原生「Sign in with Apple」用 App Bundle ID，两者 ID 不同，都需被接受。</p>
    */
    @SerializedName("ExternalAppleAdditionalClientIds")
    @Expose
    private String ExternalAppleAdditionalClientIds;

    /**
    * <p>apple OAuth client id</p>
    */
    @SerializedName("ExternalAppleClientId")
    @Expose
    private String ExternalAppleClientId;

    /**
    * <p>apple 启用开关</p>
    */
    @SerializedName("ExternalAppleEnabled")
    @Expose
    private Boolean ExternalAppleEnabled;

    /**
    * <p>apple OAuth client secret(敏感)</p>
    */
    @SerializedName("ExternalAppleSecret")
    @Expose
    private String ExternalAppleSecret;

    /**
    * <p>启用邮箱登录</p>
    */
    @SerializedName("ExternalEmailEnabled")
    @Expose
    private Boolean ExternalEmailEnabled;

    /**
    * <p>启用邮箱MagicLink</p>
    */
    @SerializedName("ExternalEmailMagicLinkEnabled")
    @Expose
    private Boolean ExternalEmailMagicLinkEnabled;

    /**
    * <p>启用手机号登录</p>
    */
    @SerializedName("ExternalPhoneEnabled")
    @Expose
    private Boolean ExternalPhoneEnabled;

    /**
    * <p>允许未验证邮箱登录</p>
    */
    @SerializedName("MailerAllowUnverifiedEmailSignIns")
    @Expose
    private Boolean MailerAllowUnverifiedEmailSignIns;

    /**
    * <p>免邮箱验证</p>
    */
    @SerializedName("MailerAUTOCONFIRM")
    @Expose
    private Boolean MailerAUTOCONFIRM;

    /**
    * <p>邮件OTP过期(秒)</p>
    */
    @SerializedName("MailerOtpExp")
    @Expose
    private Long MailerOtpExp;

    /**
    * <p>邮件OTP长度</p>
    */
    @SerializedName("MailerOtpLength")
    @Expose
    private Long MailerOtpLength;

    /**
    * <p>安全邮箱变更</p>
    */
    @SerializedName("MailerSecureEmailChangeEnabled")
    @Expose
    private Boolean MailerSecureEmailChangeEnabled;

    /**
    * <p>匿名用户请求上限</p>
    */
    @SerializedName("RateLimitAnonymousUsers")
    @Expose
    private Long RateLimitAnonymousUsers;

    /**
    * <p>每小时发信上限</p>
    */
    @SerializedName("RateLimitEmailSent")
    @Expose
    private Long RateLimitEmailSent;

    /**
    * <p>每小时OTP上限</p>
    */
    @SerializedName("RateLimitOtp")
    @Expose
    private Long RateLimitOtp;

    /**
    * <p>每小时发短信上限</p>
    */
    @SerializedName("RateLimitSmsSent")
    @Expose
    private Long RateLimitSmsSent;

    /**
    * <p>5分钟token refresh上限</p>
    */
    @SerializedName("RateLimitTokenRefresh")
    @Expose
    private Long RateLimitTokenRefresh;

    /**
    * <p>5分钟verify上限</p>
    */
    @SerializedName("RateLimitVerify")
    @Expose
    private Long RateLimitVerify;

    /**
    * <p>是否免短信验证直接确认手机号</p>
    */
    @SerializedName("SmsAUTOCONFIRM")
    @Expose
    private Boolean SmsAUTOCONFIRM;

    /**
    * <p>短信OTP过期时间(秒)</p>
    */
    @SerializedName("SmsOtpExp")
    @Expose
    private Long SmsOtpExp;

    /**
    * <p>短信OTP长度</p>
    */
    @SerializedName("SmsOtpLength")
    @Expose
    private Long SmsOtpLength;

    /**
    * <p>短信服务商(twilio/messagebird/textlocal/vonage等)</p>
    */
    @SerializedName("SmsProvider")
    @Expose
    private String SmsProvider;

    /**
    * <p>测试用固定OTP(手机号:验证码,多个逗号分隔)</p>
    */
    @SerializedName("SmsTestOtp")
    @Expose
    private String SmsTestOtp;

    /**
    * <p>SMTP管理员邮箱</p>
    */
    @SerializedName("SmtpAdminEmail")
    @Expose
    private String SmtpAdminEmail;

    /**
    * <p>自定义SMTP头(JSON)</p>
    */
    @SerializedName("SmtpHeaders")
    @Expose
    private String SmtpHeaders;

    /**
    * <p>SMTP主机</p>
    */
    @SerializedName("SmtpHost")
    @Expose
    private String SmtpHost;

    /**
    * <p>SMTP日志</p>
    */
    @SerializedName("SmtpLoggingEnabled")
    @Expose
    private Boolean SmtpLoggingEnabled;

    /**
    * <p>最短发信间隔(秒)</p>
    */
    @SerializedName("SmtpMaxFrequency")
    @Expose
    private Long SmtpMaxFrequency;

    /**
    * <p>SMTP密码(敏感)</p>
    */
    @SerializedName("SmtpPass")
    @Expose
    private String SmtpPass;

    /**
    * <p>SMTP端口</p>
    */
    @SerializedName("SmtpPort")
    @Expose
    private Long SmtpPort;

    /**
    * <p>发件人名称</p>
    */
    @SerializedName("SmtpSenderName")
    @Expose
    private String SmtpSenderName;

    /**
    * <p>SMTP用户</p>
    */
    @SerializedName("SmtpUser")
    @Expose
    private String SmtpUser;

    /**
    * <p>重定向白名单(CSV)</p>
    */
    @SerializedName("UriAllowList")
    @Expose
    private String UriAllowList;

    /**
    * <p>更新时需要输入当前密码</p>
    */
    @SerializedName("SecurityUpdatePwdCurrentPwd")
    @Expose
    private Boolean SecurityUpdatePwdCurrentPwd;

    /**
    * <p>允许没有电子邮件地址的用户使用</p>
    */
    @SerializedName("ExternalAppleEmailOptional")
    @Expose
    private Boolean ExternalAppleEmailOptional;

    /**
    * <p>测试OTP有效期截止时间</p>
    */
    @SerializedName("SmsTestOtpValidUntil")
    @Expose
    private String SmsTestOtpValidUntil;

    /**
    * <p>BYO短信授权方式(secret_key=自填密钥,默认;assume_role=CAM策略授权,仅腾讯云,发送时按envID取STS临时凭证,无需托管密钥)</p>
    */
    @SerializedName("SmsBYOAuthType")
    @Expose
    private String SmsBYOAuthType;

    /**
    * <p>BYO短信 SecretId(阿里云为AccessKey ID;auth_type=secret_key时必填,明文存储可回显)</p>
    */
    @SerializedName("SmsBYOSecretId")
    @Expose
    private String SmsBYOSecretId;

    /**
    * <p>BYO短信 SecretKey(阿里云为AccessKey Secret;敏感,加密落库,回读掩码)</p>
    */
    @SerializedName("SmsBYOSecretKey")
    @Expose
    private String SmsBYOSecretKey;

    /**
    * <p>BYO短信凭据keyID(凭据管理服务托管密钥的引用,与自填密钥二选一)</p>
    */
    @SerializedName("SmsBYOCredentialKeyId")
    @Expose
    private String SmsBYOCredentialKeyId;

    /**
    * <p>腾讯云短信 SDK AppId(仅腾讯云;阿里云无需填写)</p>
    */
    @SerializedName("SmsBYOSdkAppId")
    @Expose
    private String SmsBYOSdkAppId;

    /**
    * <p>短信签名(腾讯云/阿里云通用)</p>
    */
    @SerializedName("SmsBYOSignName")
    @Expose
    private String SmsBYOSignName;

    /**
    * <p>短信模板ID(阿里云填模板CODE;模板变量固定为${code})</p>
    */
    @SerializedName("SmsBYOTemplateId")
    @Expose
    private String SmsBYOTemplateId;

    /**
    * <p>短信SenderId(可选,仅腾讯云国际/港澳台短信,国内必须为空)</p>
    */
    @SerializedName("SmsBYOSenderId")
    @Expose
    private String SmsBYOSenderId;

    /**
    * <p>当短信自定义模板含多个占位符时，平台只负责生成验证码值，其余占位符由调用方在此提供。  无需提供验证码对应的占位的值，验证码由云开发平台侧生成。 如果是命名占位的服务商的短信模板，这里的参数按照需要对应的占位的key和value，会按照对应的key和value在发送短信时，填充到模板中。 如果是序号占位的服务商的短信模板，这里的参数不需要key, 只需要填写对应的value, 会按照填写的顺序依次填充到模板中。</p><p>参数格式：必须是json类型的字符串</p>
    */
    @SerializedName("SmsBYOTemplateExtendParam")
    @Expose
    private String SmsBYOTemplateExtendParam;

    /**
    * <p>短信验证码发送通道类型。</p><p>枚举值：</p><ul><li>template： 自定义短信模板配置，需要配置对应的短信服务商使用<br>腾讯云 · 凭据管理服务托管（keyID(云开发平台-扩展功能-授权管理界面获取， 如果不填会默认创建一个key) + ak/sk）<br>&quot;Config&quot;: {<br>  &quot;SmsBYOType&quot;: &quot;template&quot;,<br>  &quot;SmsProvider&quot;: &quot;tencent&quot;,<br>  &quot;SmsBYOAuthType&quot;: &quot;secret_key&quot;,<br>  &quot;SmsBYOSdkAppId&quot;: &quot;1400000000&quot;,<br>  &quot;SmsBYOSignName&quot;: &quot;签名&quot;,<br>  &quot;SmsBYOTemplateId&quot;: &quot;123456&quot;,<br>  &quot;SmsBYOCredentialKeyId&quot;: &quot;smsLoginKey_tencent_cn&quot;,<br>  &quot;SmsBYOSecretId&quot;: &quot;AKID-xxx&quot;,<br>  &quot;SmsBYOSecretKey&quot;: &quot;sk-xxx&quot;<br>}<br>腾讯云 · CAM 策略授权（仅限同一个uin账号下）<br>&quot;Config&quot;: {<br>  &quot;SmsBYOType&quot;: &quot;template&quot;,<br>  &quot;SmsProvider&quot;: &quot;tencent&quot;,<br>  &quot;SmsBYOAuthType&quot;: &quot;assume_role&quot;,<br>  &quot;SmsBYOSdkAppId&quot;: &quot;1400000000&quot;,<br>  &quot;SmsBYOSignName&quot;: &quot;签名&quot;,<br>  &quot;SmsBYOTemplateId&quot;: &quot;123456&quot;<br>}</li><li>function： 使用云函数作为短信发送通道，需配合 CloudFunction 参数使用</li></ul>
    */
    @SerializedName("SmsBYOType")
    @Expose
    private String SmsBYOType;

    /**
    * <p>发送验证码的云函数名，当前仅支持 SendVerificationCode。</p><p>函数入参：</p><ul><li>Mobile：字符串（手机号，连续 E.164 格式，如 +8613800000000）</li><li>VerificationCode：字符串（验证码，如 123456）</li></ul><p>函数返回值：</p><ul><li>ErrorCode：int（0 表示成功，非 0 表示失败）</li><li>ErrorMessage：字符串（ErrorCode 非 0 时返回错误信息）</li></ul>
    */
    @SerializedName("SmsBYOFunctionName")
    @Expose
    private String SmsBYOFunctionName;

    /**
    * <p>Google 登录总开关。默认 false。关闭后 /authorize?provider=google 与 signInWithIdToken（google issuer）均不可用</p>
    */
    @SerializedName("ExternalGoogleEnabled")
    @Expose
    private Boolean ExternalGoogleEnabled;

    /**
    * <p>Google Cloud Console 创建的 OAuth Client ID（通常是 xxx.apps.googleusercontent.com）。</p>
    */
    @SerializedName("ExternalGoogleClientId")
    @Expose
    private String ExternalGoogleClientId;

    /**
    * <p>Google Client Id对应的Client Secret（GOCSPX- 前缀）。</p>
    */
    @SerializedName("ExternalGoogleSecret")
    @Expose
    private String ExternalGoogleSecret;

    /**
    * <p>Google附加的Client ID。<br>在主 Client ID 之外，追加该 provider 可接受的其他 Client ID，用于 id_token 的 aud 校验白名单。仅 grant_type=id_token 登录（原生 SDK 登录）；授权码流程只用主 Client ID。<br>使用场景：<br>Web / iOS / Android 在 Google Cloud Console 是三个独立 OAuth Client，client_id 各不相同。原生端用 Google SDK 登录拿到的 id_token，其 aud 是平台自己的 client_id，不是 Web 端的。不配则报 Unacceptable audience in id_token。</p>
    */
    @SerializedName("ExternalGoogleAdditionalClientIds")
    @Expose
    private String ExternalGoogleAdditionalClientIds;

    /**
    * <p>Google跳过 OIDC id_token 的 nonce 校验。默认 false。仅当第三方端自身不回传 nonce 时才开，开启会削弱重放防护，生产不建议</p>
    */
    @SerializedName("ExternalGoogleSkipNonceCheck")
    @Expose
    private Boolean ExternalGoogleSkipNonceCheck;

    /**
     * Get <p>启用自定义OAuth Provider</p> 
     * @return CustomOauthEnabled <p>启用自定义OAuth Provider</p>
     */
    public Boolean getCustomOauthEnabled() {
        return this.CustomOauthEnabled;
    }

    /**
     * Set <p>启用自定义OAuth Provider</p>
     * @param CustomOauthEnabled <p>启用自定义OAuth Provider</p>
     */
    public void setCustomOauthEnabled(Boolean CustomOauthEnabled) {
        this.CustomOauthEnabled = CustomOauthEnabled;
    }

    /**
     * Get <p>关闭注册</p> 
     * @return DisableSignup <p>关闭注册</p>
     */
    public Boolean getDisableSignup() {
        return this.DisableSignup;
    }

    /**
     * Set <p>关闭注册</p>
     * @param DisableSignup <p>关闭注册</p>
     */
    public void setDisableSignup(Boolean DisableSignup) {
        this.DisableSignup = DisableSignup;
    }

    /**
     * Get <p>允许匿名用户</p> 
     * @return ExternalAnonymousUsersEnabled <p>允许匿名用户</p>
     */
    public Boolean getExternalAnonymousUsersEnabled() {
        return this.ExternalAnonymousUsersEnabled;
    }

    /**
     * Set <p>允许匿名用户</p>
     * @param ExternalAnonymousUsersEnabled <p>允许匿名用户</p>
     */
    public void setExternalAnonymousUsersEnabled(Boolean ExternalAnonymousUsersEnabled) {
        this.ExternalAnonymousUsersEnabled = ExternalAnonymousUsersEnabled;
    }

    /**
     * Get <p>Apple 附加client id。<br>在主 Client ID 之外，追加该 provider 可接受的其他 Client ID，用于 id_token 的 aud 校验白名单。仅 grant_type=id_token 登录（原生 SDK 登录）；授权码流程只用主 Client ID。<br>使用场景：<br>Apple 的 Web 登录用 Services ID，iOS/macOS 原生「Sign in with Apple」用 App Bundle ID，两者 ID 不同，都需被接受。</p> 
     * @return ExternalAppleAdditionalClientIds <p>Apple 附加client id。<br>在主 Client ID 之外，追加该 provider 可接受的其他 Client ID，用于 id_token 的 aud 校验白名单。仅 grant_type=id_token 登录（原生 SDK 登录）；授权码流程只用主 Client ID。<br>使用场景：<br>Apple 的 Web 登录用 Services ID，iOS/macOS 原生「Sign in with Apple」用 App Bundle ID，两者 ID 不同，都需被接受。</p>
     */
    public String getExternalAppleAdditionalClientIds() {
        return this.ExternalAppleAdditionalClientIds;
    }

    /**
     * Set <p>Apple 附加client id。<br>在主 Client ID 之外，追加该 provider 可接受的其他 Client ID，用于 id_token 的 aud 校验白名单。仅 grant_type=id_token 登录（原生 SDK 登录）；授权码流程只用主 Client ID。<br>使用场景：<br>Apple 的 Web 登录用 Services ID，iOS/macOS 原生「Sign in with Apple」用 App Bundle ID，两者 ID 不同，都需被接受。</p>
     * @param ExternalAppleAdditionalClientIds <p>Apple 附加client id。<br>在主 Client ID 之外，追加该 provider 可接受的其他 Client ID，用于 id_token 的 aud 校验白名单。仅 grant_type=id_token 登录（原生 SDK 登录）；授权码流程只用主 Client ID。<br>使用场景：<br>Apple 的 Web 登录用 Services ID，iOS/macOS 原生「Sign in with Apple」用 App Bundle ID，两者 ID 不同，都需被接受。</p>
     */
    public void setExternalAppleAdditionalClientIds(String ExternalAppleAdditionalClientIds) {
        this.ExternalAppleAdditionalClientIds = ExternalAppleAdditionalClientIds;
    }

    /**
     * Get <p>apple OAuth client id</p> 
     * @return ExternalAppleClientId <p>apple OAuth client id</p>
     */
    public String getExternalAppleClientId() {
        return this.ExternalAppleClientId;
    }

    /**
     * Set <p>apple OAuth client id</p>
     * @param ExternalAppleClientId <p>apple OAuth client id</p>
     */
    public void setExternalAppleClientId(String ExternalAppleClientId) {
        this.ExternalAppleClientId = ExternalAppleClientId;
    }

    /**
     * Get <p>apple 启用开关</p> 
     * @return ExternalAppleEnabled <p>apple 启用开关</p>
     */
    public Boolean getExternalAppleEnabled() {
        return this.ExternalAppleEnabled;
    }

    /**
     * Set <p>apple 启用开关</p>
     * @param ExternalAppleEnabled <p>apple 启用开关</p>
     */
    public void setExternalAppleEnabled(Boolean ExternalAppleEnabled) {
        this.ExternalAppleEnabled = ExternalAppleEnabled;
    }

    /**
     * Get <p>apple OAuth client secret(敏感)</p> 
     * @return ExternalAppleSecret <p>apple OAuth client secret(敏感)</p>
     */
    public String getExternalAppleSecret() {
        return this.ExternalAppleSecret;
    }

    /**
     * Set <p>apple OAuth client secret(敏感)</p>
     * @param ExternalAppleSecret <p>apple OAuth client secret(敏感)</p>
     */
    public void setExternalAppleSecret(String ExternalAppleSecret) {
        this.ExternalAppleSecret = ExternalAppleSecret;
    }

    /**
     * Get <p>启用邮箱登录</p> 
     * @return ExternalEmailEnabled <p>启用邮箱登录</p>
     */
    public Boolean getExternalEmailEnabled() {
        return this.ExternalEmailEnabled;
    }

    /**
     * Set <p>启用邮箱登录</p>
     * @param ExternalEmailEnabled <p>启用邮箱登录</p>
     */
    public void setExternalEmailEnabled(Boolean ExternalEmailEnabled) {
        this.ExternalEmailEnabled = ExternalEmailEnabled;
    }

    /**
     * Get <p>启用邮箱MagicLink</p> 
     * @return ExternalEmailMagicLinkEnabled <p>启用邮箱MagicLink</p>
     */
    public Boolean getExternalEmailMagicLinkEnabled() {
        return this.ExternalEmailMagicLinkEnabled;
    }

    /**
     * Set <p>启用邮箱MagicLink</p>
     * @param ExternalEmailMagicLinkEnabled <p>启用邮箱MagicLink</p>
     */
    public void setExternalEmailMagicLinkEnabled(Boolean ExternalEmailMagicLinkEnabled) {
        this.ExternalEmailMagicLinkEnabled = ExternalEmailMagicLinkEnabled;
    }

    /**
     * Get <p>启用手机号登录</p> 
     * @return ExternalPhoneEnabled <p>启用手机号登录</p>
     */
    public Boolean getExternalPhoneEnabled() {
        return this.ExternalPhoneEnabled;
    }

    /**
     * Set <p>启用手机号登录</p>
     * @param ExternalPhoneEnabled <p>启用手机号登录</p>
     */
    public void setExternalPhoneEnabled(Boolean ExternalPhoneEnabled) {
        this.ExternalPhoneEnabled = ExternalPhoneEnabled;
    }

    /**
     * Get <p>允许未验证邮箱登录</p> 
     * @return MailerAllowUnverifiedEmailSignIns <p>允许未验证邮箱登录</p>
     */
    public Boolean getMailerAllowUnverifiedEmailSignIns() {
        return this.MailerAllowUnverifiedEmailSignIns;
    }

    /**
     * Set <p>允许未验证邮箱登录</p>
     * @param MailerAllowUnverifiedEmailSignIns <p>允许未验证邮箱登录</p>
     */
    public void setMailerAllowUnverifiedEmailSignIns(Boolean MailerAllowUnverifiedEmailSignIns) {
        this.MailerAllowUnverifiedEmailSignIns = MailerAllowUnverifiedEmailSignIns;
    }

    /**
     * Get <p>免邮箱验证</p> 
     * @return MailerAUTOCONFIRM <p>免邮箱验证</p>
     */
    public Boolean getMailerAUTOCONFIRM() {
        return this.MailerAUTOCONFIRM;
    }

    /**
     * Set <p>免邮箱验证</p>
     * @param MailerAUTOCONFIRM <p>免邮箱验证</p>
     */
    public void setMailerAUTOCONFIRM(Boolean MailerAUTOCONFIRM) {
        this.MailerAUTOCONFIRM = MailerAUTOCONFIRM;
    }

    /**
     * Get <p>邮件OTP过期(秒)</p> 
     * @return MailerOtpExp <p>邮件OTP过期(秒)</p>
     */
    public Long getMailerOtpExp() {
        return this.MailerOtpExp;
    }

    /**
     * Set <p>邮件OTP过期(秒)</p>
     * @param MailerOtpExp <p>邮件OTP过期(秒)</p>
     */
    public void setMailerOtpExp(Long MailerOtpExp) {
        this.MailerOtpExp = MailerOtpExp;
    }

    /**
     * Get <p>邮件OTP长度</p> 
     * @return MailerOtpLength <p>邮件OTP长度</p>
     */
    public Long getMailerOtpLength() {
        return this.MailerOtpLength;
    }

    /**
     * Set <p>邮件OTP长度</p>
     * @param MailerOtpLength <p>邮件OTP长度</p>
     */
    public void setMailerOtpLength(Long MailerOtpLength) {
        this.MailerOtpLength = MailerOtpLength;
    }

    /**
     * Get <p>安全邮箱变更</p> 
     * @return MailerSecureEmailChangeEnabled <p>安全邮箱变更</p>
     */
    public Boolean getMailerSecureEmailChangeEnabled() {
        return this.MailerSecureEmailChangeEnabled;
    }

    /**
     * Set <p>安全邮箱变更</p>
     * @param MailerSecureEmailChangeEnabled <p>安全邮箱变更</p>
     */
    public void setMailerSecureEmailChangeEnabled(Boolean MailerSecureEmailChangeEnabled) {
        this.MailerSecureEmailChangeEnabled = MailerSecureEmailChangeEnabled;
    }

    /**
     * Get <p>匿名用户请求上限</p> 
     * @return RateLimitAnonymousUsers <p>匿名用户请求上限</p>
     */
    public Long getRateLimitAnonymousUsers() {
        return this.RateLimitAnonymousUsers;
    }

    /**
     * Set <p>匿名用户请求上限</p>
     * @param RateLimitAnonymousUsers <p>匿名用户请求上限</p>
     */
    public void setRateLimitAnonymousUsers(Long RateLimitAnonymousUsers) {
        this.RateLimitAnonymousUsers = RateLimitAnonymousUsers;
    }

    /**
     * Get <p>每小时发信上限</p> 
     * @return RateLimitEmailSent <p>每小时发信上限</p>
     */
    public Long getRateLimitEmailSent() {
        return this.RateLimitEmailSent;
    }

    /**
     * Set <p>每小时发信上限</p>
     * @param RateLimitEmailSent <p>每小时发信上限</p>
     */
    public void setRateLimitEmailSent(Long RateLimitEmailSent) {
        this.RateLimitEmailSent = RateLimitEmailSent;
    }

    /**
     * Get <p>每小时OTP上限</p> 
     * @return RateLimitOtp <p>每小时OTP上限</p>
     */
    public Long getRateLimitOtp() {
        return this.RateLimitOtp;
    }

    /**
     * Set <p>每小时OTP上限</p>
     * @param RateLimitOtp <p>每小时OTP上限</p>
     */
    public void setRateLimitOtp(Long RateLimitOtp) {
        this.RateLimitOtp = RateLimitOtp;
    }

    /**
     * Get <p>每小时发短信上限</p> 
     * @return RateLimitSmsSent <p>每小时发短信上限</p>
     */
    public Long getRateLimitSmsSent() {
        return this.RateLimitSmsSent;
    }

    /**
     * Set <p>每小时发短信上限</p>
     * @param RateLimitSmsSent <p>每小时发短信上限</p>
     */
    public void setRateLimitSmsSent(Long RateLimitSmsSent) {
        this.RateLimitSmsSent = RateLimitSmsSent;
    }

    /**
     * Get <p>5分钟token refresh上限</p> 
     * @return RateLimitTokenRefresh <p>5分钟token refresh上限</p>
     */
    public Long getRateLimitTokenRefresh() {
        return this.RateLimitTokenRefresh;
    }

    /**
     * Set <p>5分钟token refresh上限</p>
     * @param RateLimitTokenRefresh <p>5分钟token refresh上限</p>
     */
    public void setRateLimitTokenRefresh(Long RateLimitTokenRefresh) {
        this.RateLimitTokenRefresh = RateLimitTokenRefresh;
    }

    /**
     * Get <p>5分钟verify上限</p> 
     * @return RateLimitVerify <p>5分钟verify上限</p>
     */
    public Long getRateLimitVerify() {
        return this.RateLimitVerify;
    }

    /**
     * Set <p>5分钟verify上限</p>
     * @param RateLimitVerify <p>5分钟verify上限</p>
     */
    public void setRateLimitVerify(Long RateLimitVerify) {
        this.RateLimitVerify = RateLimitVerify;
    }

    /**
     * Get <p>是否免短信验证直接确认手机号</p> 
     * @return SmsAUTOCONFIRM <p>是否免短信验证直接确认手机号</p>
     */
    public Boolean getSmsAUTOCONFIRM() {
        return this.SmsAUTOCONFIRM;
    }

    /**
     * Set <p>是否免短信验证直接确认手机号</p>
     * @param SmsAUTOCONFIRM <p>是否免短信验证直接确认手机号</p>
     */
    public void setSmsAUTOCONFIRM(Boolean SmsAUTOCONFIRM) {
        this.SmsAUTOCONFIRM = SmsAUTOCONFIRM;
    }

    /**
     * Get <p>短信OTP过期时间(秒)</p> 
     * @return SmsOtpExp <p>短信OTP过期时间(秒)</p>
     */
    public Long getSmsOtpExp() {
        return this.SmsOtpExp;
    }

    /**
     * Set <p>短信OTP过期时间(秒)</p>
     * @param SmsOtpExp <p>短信OTP过期时间(秒)</p>
     */
    public void setSmsOtpExp(Long SmsOtpExp) {
        this.SmsOtpExp = SmsOtpExp;
    }

    /**
     * Get <p>短信OTP长度</p> 
     * @return SmsOtpLength <p>短信OTP长度</p>
     */
    public Long getSmsOtpLength() {
        return this.SmsOtpLength;
    }

    /**
     * Set <p>短信OTP长度</p>
     * @param SmsOtpLength <p>短信OTP长度</p>
     */
    public void setSmsOtpLength(Long SmsOtpLength) {
        this.SmsOtpLength = SmsOtpLength;
    }

    /**
     * Get <p>短信服务商(twilio/messagebird/textlocal/vonage等)</p> 
     * @return SmsProvider <p>短信服务商(twilio/messagebird/textlocal/vonage等)</p>
     */
    public String getSmsProvider() {
        return this.SmsProvider;
    }

    /**
     * Set <p>短信服务商(twilio/messagebird/textlocal/vonage等)</p>
     * @param SmsProvider <p>短信服务商(twilio/messagebird/textlocal/vonage等)</p>
     */
    public void setSmsProvider(String SmsProvider) {
        this.SmsProvider = SmsProvider;
    }

    /**
     * Get <p>测试用固定OTP(手机号:验证码,多个逗号分隔)</p> 
     * @return SmsTestOtp <p>测试用固定OTP(手机号:验证码,多个逗号分隔)</p>
     */
    public String getSmsTestOtp() {
        return this.SmsTestOtp;
    }

    /**
     * Set <p>测试用固定OTP(手机号:验证码,多个逗号分隔)</p>
     * @param SmsTestOtp <p>测试用固定OTP(手机号:验证码,多个逗号分隔)</p>
     */
    public void setSmsTestOtp(String SmsTestOtp) {
        this.SmsTestOtp = SmsTestOtp;
    }

    /**
     * Get <p>SMTP管理员邮箱</p> 
     * @return SmtpAdminEmail <p>SMTP管理员邮箱</p>
     */
    public String getSmtpAdminEmail() {
        return this.SmtpAdminEmail;
    }

    /**
     * Set <p>SMTP管理员邮箱</p>
     * @param SmtpAdminEmail <p>SMTP管理员邮箱</p>
     */
    public void setSmtpAdminEmail(String SmtpAdminEmail) {
        this.SmtpAdminEmail = SmtpAdminEmail;
    }

    /**
     * Get <p>自定义SMTP头(JSON)</p> 
     * @return SmtpHeaders <p>自定义SMTP头(JSON)</p>
     */
    public String getSmtpHeaders() {
        return this.SmtpHeaders;
    }

    /**
     * Set <p>自定义SMTP头(JSON)</p>
     * @param SmtpHeaders <p>自定义SMTP头(JSON)</p>
     */
    public void setSmtpHeaders(String SmtpHeaders) {
        this.SmtpHeaders = SmtpHeaders;
    }

    /**
     * Get <p>SMTP主机</p> 
     * @return SmtpHost <p>SMTP主机</p>
     */
    public String getSmtpHost() {
        return this.SmtpHost;
    }

    /**
     * Set <p>SMTP主机</p>
     * @param SmtpHost <p>SMTP主机</p>
     */
    public void setSmtpHost(String SmtpHost) {
        this.SmtpHost = SmtpHost;
    }

    /**
     * Get <p>SMTP日志</p> 
     * @return SmtpLoggingEnabled <p>SMTP日志</p>
     */
    public Boolean getSmtpLoggingEnabled() {
        return this.SmtpLoggingEnabled;
    }

    /**
     * Set <p>SMTP日志</p>
     * @param SmtpLoggingEnabled <p>SMTP日志</p>
     */
    public void setSmtpLoggingEnabled(Boolean SmtpLoggingEnabled) {
        this.SmtpLoggingEnabled = SmtpLoggingEnabled;
    }

    /**
     * Get <p>最短发信间隔(秒)</p> 
     * @return SmtpMaxFrequency <p>最短发信间隔(秒)</p>
     */
    public Long getSmtpMaxFrequency() {
        return this.SmtpMaxFrequency;
    }

    /**
     * Set <p>最短发信间隔(秒)</p>
     * @param SmtpMaxFrequency <p>最短发信间隔(秒)</p>
     */
    public void setSmtpMaxFrequency(Long SmtpMaxFrequency) {
        this.SmtpMaxFrequency = SmtpMaxFrequency;
    }

    /**
     * Get <p>SMTP密码(敏感)</p> 
     * @return SmtpPass <p>SMTP密码(敏感)</p>
     */
    public String getSmtpPass() {
        return this.SmtpPass;
    }

    /**
     * Set <p>SMTP密码(敏感)</p>
     * @param SmtpPass <p>SMTP密码(敏感)</p>
     */
    public void setSmtpPass(String SmtpPass) {
        this.SmtpPass = SmtpPass;
    }

    /**
     * Get <p>SMTP端口</p> 
     * @return SmtpPort <p>SMTP端口</p>
     */
    public Long getSmtpPort() {
        return this.SmtpPort;
    }

    /**
     * Set <p>SMTP端口</p>
     * @param SmtpPort <p>SMTP端口</p>
     */
    public void setSmtpPort(Long SmtpPort) {
        this.SmtpPort = SmtpPort;
    }

    /**
     * Get <p>发件人名称</p> 
     * @return SmtpSenderName <p>发件人名称</p>
     */
    public String getSmtpSenderName() {
        return this.SmtpSenderName;
    }

    /**
     * Set <p>发件人名称</p>
     * @param SmtpSenderName <p>发件人名称</p>
     */
    public void setSmtpSenderName(String SmtpSenderName) {
        this.SmtpSenderName = SmtpSenderName;
    }

    /**
     * Get <p>SMTP用户</p> 
     * @return SmtpUser <p>SMTP用户</p>
     */
    public String getSmtpUser() {
        return this.SmtpUser;
    }

    /**
     * Set <p>SMTP用户</p>
     * @param SmtpUser <p>SMTP用户</p>
     */
    public void setSmtpUser(String SmtpUser) {
        this.SmtpUser = SmtpUser;
    }

    /**
     * Get <p>重定向白名单(CSV)</p> 
     * @return UriAllowList <p>重定向白名单(CSV)</p>
     */
    public String getUriAllowList() {
        return this.UriAllowList;
    }

    /**
     * Set <p>重定向白名单(CSV)</p>
     * @param UriAllowList <p>重定向白名单(CSV)</p>
     */
    public void setUriAllowList(String UriAllowList) {
        this.UriAllowList = UriAllowList;
    }

    /**
     * Get <p>更新时需要输入当前密码</p> 
     * @return SecurityUpdatePwdCurrentPwd <p>更新时需要输入当前密码</p>
     */
    public Boolean getSecurityUpdatePwdCurrentPwd() {
        return this.SecurityUpdatePwdCurrentPwd;
    }

    /**
     * Set <p>更新时需要输入当前密码</p>
     * @param SecurityUpdatePwdCurrentPwd <p>更新时需要输入当前密码</p>
     */
    public void setSecurityUpdatePwdCurrentPwd(Boolean SecurityUpdatePwdCurrentPwd) {
        this.SecurityUpdatePwdCurrentPwd = SecurityUpdatePwdCurrentPwd;
    }

    /**
     * Get <p>允许没有电子邮件地址的用户使用</p> 
     * @return ExternalAppleEmailOptional <p>允许没有电子邮件地址的用户使用</p>
     */
    public Boolean getExternalAppleEmailOptional() {
        return this.ExternalAppleEmailOptional;
    }

    /**
     * Set <p>允许没有电子邮件地址的用户使用</p>
     * @param ExternalAppleEmailOptional <p>允许没有电子邮件地址的用户使用</p>
     */
    public void setExternalAppleEmailOptional(Boolean ExternalAppleEmailOptional) {
        this.ExternalAppleEmailOptional = ExternalAppleEmailOptional;
    }

    /**
     * Get <p>测试OTP有效期截止时间</p> 
     * @return SmsTestOtpValidUntil <p>测试OTP有效期截止时间</p>
     */
    public String getSmsTestOtpValidUntil() {
        return this.SmsTestOtpValidUntil;
    }

    /**
     * Set <p>测试OTP有效期截止时间</p>
     * @param SmsTestOtpValidUntil <p>测试OTP有效期截止时间</p>
     */
    public void setSmsTestOtpValidUntil(String SmsTestOtpValidUntil) {
        this.SmsTestOtpValidUntil = SmsTestOtpValidUntil;
    }

    /**
     * Get <p>BYO短信授权方式(secret_key=自填密钥,默认;assume_role=CAM策略授权,仅腾讯云,发送时按envID取STS临时凭证,无需托管密钥)</p> 
     * @return SmsBYOAuthType <p>BYO短信授权方式(secret_key=自填密钥,默认;assume_role=CAM策略授权,仅腾讯云,发送时按envID取STS临时凭证,无需托管密钥)</p>
     */
    public String getSmsBYOAuthType() {
        return this.SmsBYOAuthType;
    }

    /**
     * Set <p>BYO短信授权方式(secret_key=自填密钥,默认;assume_role=CAM策略授权,仅腾讯云,发送时按envID取STS临时凭证,无需托管密钥)</p>
     * @param SmsBYOAuthType <p>BYO短信授权方式(secret_key=自填密钥,默认;assume_role=CAM策略授权,仅腾讯云,发送时按envID取STS临时凭证,无需托管密钥)</p>
     */
    public void setSmsBYOAuthType(String SmsBYOAuthType) {
        this.SmsBYOAuthType = SmsBYOAuthType;
    }

    /**
     * Get <p>BYO短信 SecretId(阿里云为AccessKey ID;auth_type=secret_key时必填,明文存储可回显)</p> 
     * @return SmsBYOSecretId <p>BYO短信 SecretId(阿里云为AccessKey ID;auth_type=secret_key时必填,明文存储可回显)</p>
     */
    public String getSmsBYOSecretId() {
        return this.SmsBYOSecretId;
    }

    /**
     * Set <p>BYO短信 SecretId(阿里云为AccessKey ID;auth_type=secret_key时必填,明文存储可回显)</p>
     * @param SmsBYOSecretId <p>BYO短信 SecretId(阿里云为AccessKey ID;auth_type=secret_key时必填,明文存储可回显)</p>
     */
    public void setSmsBYOSecretId(String SmsBYOSecretId) {
        this.SmsBYOSecretId = SmsBYOSecretId;
    }

    /**
     * Get <p>BYO短信 SecretKey(阿里云为AccessKey Secret;敏感,加密落库,回读掩码)</p> 
     * @return SmsBYOSecretKey <p>BYO短信 SecretKey(阿里云为AccessKey Secret;敏感,加密落库,回读掩码)</p>
     */
    public String getSmsBYOSecretKey() {
        return this.SmsBYOSecretKey;
    }

    /**
     * Set <p>BYO短信 SecretKey(阿里云为AccessKey Secret;敏感,加密落库,回读掩码)</p>
     * @param SmsBYOSecretKey <p>BYO短信 SecretKey(阿里云为AccessKey Secret;敏感,加密落库,回读掩码)</p>
     */
    public void setSmsBYOSecretKey(String SmsBYOSecretKey) {
        this.SmsBYOSecretKey = SmsBYOSecretKey;
    }

    /**
     * Get <p>BYO短信凭据keyID(凭据管理服务托管密钥的引用,与自填密钥二选一)</p> 
     * @return SmsBYOCredentialKeyId <p>BYO短信凭据keyID(凭据管理服务托管密钥的引用,与自填密钥二选一)</p>
     */
    public String getSmsBYOCredentialKeyId() {
        return this.SmsBYOCredentialKeyId;
    }

    /**
     * Set <p>BYO短信凭据keyID(凭据管理服务托管密钥的引用,与自填密钥二选一)</p>
     * @param SmsBYOCredentialKeyId <p>BYO短信凭据keyID(凭据管理服务托管密钥的引用,与自填密钥二选一)</p>
     */
    public void setSmsBYOCredentialKeyId(String SmsBYOCredentialKeyId) {
        this.SmsBYOCredentialKeyId = SmsBYOCredentialKeyId;
    }

    /**
     * Get <p>腾讯云短信 SDK AppId(仅腾讯云;阿里云无需填写)</p> 
     * @return SmsBYOSdkAppId <p>腾讯云短信 SDK AppId(仅腾讯云;阿里云无需填写)</p>
     */
    public String getSmsBYOSdkAppId() {
        return this.SmsBYOSdkAppId;
    }

    /**
     * Set <p>腾讯云短信 SDK AppId(仅腾讯云;阿里云无需填写)</p>
     * @param SmsBYOSdkAppId <p>腾讯云短信 SDK AppId(仅腾讯云;阿里云无需填写)</p>
     */
    public void setSmsBYOSdkAppId(String SmsBYOSdkAppId) {
        this.SmsBYOSdkAppId = SmsBYOSdkAppId;
    }

    /**
     * Get <p>短信签名(腾讯云/阿里云通用)</p> 
     * @return SmsBYOSignName <p>短信签名(腾讯云/阿里云通用)</p>
     */
    public String getSmsBYOSignName() {
        return this.SmsBYOSignName;
    }

    /**
     * Set <p>短信签名(腾讯云/阿里云通用)</p>
     * @param SmsBYOSignName <p>短信签名(腾讯云/阿里云通用)</p>
     */
    public void setSmsBYOSignName(String SmsBYOSignName) {
        this.SmsBYOSignName = SmsBYOSignName;
    }

    /**
     * Get <p>短信模板ID(阿里云填模板CODE;模板变量固定为${code})</p> 
     * @return SmsBYOTemplateId <p>短信模板ID(阿里云填模板CODE;模板变量固定为${code})</p>
     */
    public String getSmsBYOTemplateId() {
        return this.SmsBYOTemplateId;
    }

    /**
     * Set <p>短信模板ID(阿里云填模板CODE;模板变量固定为${code})</p>
     * @param SmsBYOTemplateId <p>短信模板ID(阿里云填模板CODE;模板变量固定为${code})</p>
     */
    public void setSmsBYOTemplateId(String SmsBYOTemplateId) {
        this.SmsBYOTemplateId = SmsBYOTemplateId;
    }

    /**
     * Get <p>短信SenderId(可选,仅腾讯云国际/港澳台短信,国内必须为空)</p> 
     * @return SmsBYOSenderId <p>短信SenderId(可选,仅腾讯云国际/港澳台短信,国内必须为空)</p>
     */
    public String getSmsBYOSenderId() {
        return this.SmsBYOSenderId;
    }

    /**
     * Set <p>短信SenderId(可选,仅腾讯云国际/港澳台短信,国内必须为空)</p>
     * @param SmsBYOSenderId <p>短信SenderId(可选,仅腾讯云国际/港澳台短信,国内必须为空)</p>
     */
    public void setSmsBYOSenderId(String SmsBYOSenderId) {
        this.SmsBYOSenderId = SmsBYOSenderId;
    }

    /**
     * Get <p>当短信自定义模板含多个占位符时，平台只负责生成验证码值，其余占位符由调用方在此提供。  无需提供验证码对应的占位的值，验证码由云开发平台侧生成。 如果是命名占位的服务商的短信模板，这里的参数按照需要对应的占位的key和value，会按照对应的key和value在发送短信时，填充到模板中。 如果是序号占位的服务商的短信模板，这里的参数不需要key, 只需要填写对应的value, 会按照填写的顺序依次填充到模板中。</p><p>参数格式：必须是json类型的字符串</p> 
     * @return SmsBYOTemplateExtendParam <p>当短信自定义模板含多个占位符时，平台只负责生成验证码值，其余占位符由调用方在此提供。  无需提供验证码对应的占位的值，验证码由云开发平台侧生成。 如果是命名占位的服务商的短信模板，这里的参数按照需要对应的占位的key和value，会按照对应的key和value在发送短信时，填充到模板中。 如果是序号占位的服务商的短信模板，这里的参数不需要key, 只需要填写对应的value, 会按照填写的顺序依次填充到模板中。</p><p>参数格式：必须是json类型的字符串</p>
     */
    public String getSmsBYOTemplateExtendParam() {
        return this.SmsBYOTemplateExtendParam;
    }

    /**
     * Set <p>当短信自定义模板含多个占位符时，平台只负责生成验证码值，其余占位符由调用方在此提供。  无需提供验证码对应的占位的值，验证码由云开发平台侧生成。 如果是命名占位的服务商的短信模板，这里的参数按照需要对应的占位的key和value，会按照对应的key和value在发送短信时，填充到模板中。 如果是序号占位的服务商的短信模板，这里的参数不需要key, 只需要填写对应的value, 会按照填写的顺序依次填充到模板中。</p><p>参数格式：必须是json类型的字符串</p>
     * @param SmsBYOTemplateExtendParam <p>当短信自定义模板含多个占位符时，平台只负责生成验证码值，其余占位符由调用方在此提供。  无需提供验证码对应的占位的值，验证码由云开发平台侧生成。 如果是命名占位的服务商的短信模板，这里的参数按照需要对应的占位的key和value，会按照对应的key和value在发送短信时，填充到模板中。 如果是序号占位的服务商的短信模板，这里的参数不需要key, 只需要填写对应的value, 会按照填写的顺序依次填充到模板中。</p><p>参数格式：必须是json类型的字符串</p>
     */
    public void setSmsBYOTemplateExtendParam(String SmsBYOTemplateExtendParam) {
        this.SmsBYOTemplateExtendParam = SmsBYOTemplateExtendParam;
    }

    /**
     * Get <p>短信验证码发送通道类型。</p><p>枚举值：</p><ul><li>template： 自定义短信模板配置，需要配置对应的短信服务商使用<br>腾讯云 · 凭据管理服务托管（keyID(云开发平台-扩展功能-授权管理界面获取， 如果不填会默认创建一个key) + ak/sk）<br>&quot;Config&quot;: {<br>  &quot;SmsBYOType&quot;: &quot;template&quot;,<br>  &quot;SmsProvider&quot;: &quot;tencent&quot;,<br>  &quot;SmsBYOAuthType&quot;: &quot;secret_key&quot;,<br>  &quot;SmsBYOSdkAppId&quot;: &quot;1400000000&quot;,<br>  &quot;SmsBYOSignName&quot;: &quot;签名&quot;,<br>  &quot;SmsBYOTemplateId&quot;: &quot;123456&quot;,<br>  &quot;SmsBYOCredentialKeyId&quot;: &quot;smsLoginKey_tencent_cn&quot;,<br>  &quot;SmsBYOSecretId&quot;: &quot;AKID-xxx&quot;,<br>  &quot;SmsBYOSecretKey&quot;: &quot;sk-xxx&quot;<br>}<br>腾讯云 · CAM 策略授权（仅限同一个uin账号下）<br>&quot;Config&quot;: {<br>  &quot;SmsBYOType&quot;: &quot;template&quot;,<br>  &quot;SmsProvider&quot;: &quot;tencent&quot;,<br>  &quot;SmsBYOAuthType&quot;: &quot;assume_role&quot;,<br>  &quot;SmsBYOSdkAppId&quot;: &quot;1400000000&quot;,<br>  &quot;SmsBYOSignName&quot;: &quot;签名&quot;,<br>  &quot;SmsBYOTemplateId&quot;: &quot;123456&quot;<br>}</li><li>function： 使用云函数作为短信发送通道，需配合 CloudFunction 参数使用</li></ul> 
     * @return SmsBYOType <p>短信验证码发送通道类型。</p><p>枚举值：</p><ul><li>template： 自定义短信模板配置，需要配置对应的短信服务商使用<br>腾讯云 · 凭据管理服务托管（keyID(云开发平台-扩展功能-授权管理界面获取， 如果不填会默认创建一个key) + ak/sk）<br>&quot;Config&quot;: {<br>  &quot;SmsBYOType&quot;: &quot;template&quot;,<br>  &quot;SmsProvider&quot;: &quot;tencent&quot;,<br>  &quot;SmsBYOAuthType&quot;: &quot;secret_key&quot;,<br>  &quot;SmsBYOSdkAppId&quot;: &quot;1400000000&quot;,<br>  &quot;SmsBYOSignName&quot;: &quot;签名&quot;,<br>  &quot;SmsBYOTemplateId&quot;: &quot;123456&quot;,<br>  &quot;SmsBYOCredentialKeyId&quot;: &quot;smsLoginKey_tencent_cn&quot;,<br>  &quot;SmsBYOSecretId&quot;: &quot;AKID-xxx&quot;,<br>  &quot;SmsBYOSecretKey&quot;: &quot;sk-xxx&quot;<br>}<br>腾讯云 · CAM 策略授权（仅限同一个uin账号下）<br>&quot;Config&quot;: {<br>  &quot;SmsBYOType&quot;: &quot;template&quot;,<br>  &quot;SmsProvider&quot;: &quot;tencent&quot;,<br>  &quot;SmsBYOAuthType&quot;: &quot;assume_role&quot;,<br>  &quot;SmsBYOSdkAppId&quot;: &quot;1400000000&quot;,<br>  &quot;SmsBYOSignName&quot;: &quot;签名&quot;,<br>  &quot;SmsBYOTemplateId&quot;: &quot;123456&quot;<br>}</li><li>function： 使用云函数作为短信发送通道，需配合 CloudFunction 参数使用</li></ul>
     */
    public String getSmsBYOType() {
        return this.SmsBYOType;
    }

    /**
     * Set <p>短信验证码发送通道类型。</p><p>枚举值：</p><ul><li>template： 自定义短信模板配置，需要配置对应的短信服务商使用<br>腾讯云 · 凭据管理服务托管（keyID(云开发平台-扩展功能-授权管理界面获取， 如果不填会默认创建一个key) + ak/sk）<br>&quot;Config&quot;: {<br>  &quot;SmsBYOType&quot;: &quot;template&quot;,<br>  &quot;SmsProvider&quot;: &quot;tencent&quot;,<br>  &quot;SmsBYOAuthType&quot;: &quot;secret_key&quot;,<br>  &quot;SmsBYOSdkAppId&quot;: &quot;1400000000&quot;,<br>  &quot;SmsBYOSignName&quot;: &quot;签名&quot;,<br>  &quot;SmsBYOTemplateId&quot;: &quot;123456&quot;,<br>  &quot;SmsBYOCredentialKeyId&quot;: &quot;smsLoginKey_tencent_cn&quot;,<br>  &quot;SmsBYOSecretId&quot;: &quot;AKID-xxx&quot;,<br>  &quot;SmsBYOSecretKey&quot;: &quot;sk-xxx&quot;<br>}<br>腾讯云 · CAM 策略授权（仅限同一个uin账号下）<br>&quot;Config&quot;: {<br>  &quot;SmsBYOType&quot;: &quot;template&quot;,<br>  &quot;SmsProvider&quot;: &quot;tencent&quot;,<br>  &quot;SmsBYOAuthType&quot;: &quot;assume_role&quot;,<br>  &quot;SmsBYOSdkAppId&quot;: &quot;1400000000&quot;,<br>  &quot;SmsBYOSignName&quot;: &quot;签名&quot;,<br>  &quot;SmsBYOTemplateId&quot;: &quot;123456&quot;<br>}</li><li>function： 使用云函数作为短信发送通道，需配合 CloudFunction 参数使用</li></ul>
     * @param SmsBYOType <p>短信验证码发送通道类型。</p><p>枚举值：</p><ul><li>template： 自定义短信模板配置，需要配置对应的短信服务商使用<br>腾讯云 · 凭据管理服务托管（keyID(云开发平台-扩展功能-授权管理界面获取， 如果不填会默认创建一个key) + ak/sk）<br>&quot;Config&quot;: {<br>  &quot;SmsBYOType&quot;: &quot;template&quot;,<br>  &quot;SmsProvider&quot;: &quot;tencent&quot;,<br>  &quot;SmsBYOAuthType&quot;: &quot;secret_key&quot;,<br>  &quot;SmsBYOSdkAppId&quot;: &quot;1400000000&quot;,<br>  &quot;SmsBYOSignName&quot;: &quot;签名&quot;,<br>  &quot;SmsBYOTemplateId&quot;: &quot;123456&quot;,<br>  &quot;SmsBYOCredentialKeyId&quot;: &quot;smsLoginKey_tencent_cn&quot;,<br>  &quot;SmsBYOSecretId&quot;: &quot;AKID-xxx&quot;,<br>  &quot;SmsBYOSecretKey&quot;: &quot;sk-xxx&quot;<br>}<br>腾讯云 · CAM 策略授权（仅限同一个uin账号下）<br>&quot;Config&quot;: {<br>  &quot;SmsBYOType&quot;: &quot;template&quot;,<br>  &quot;SmsProvider&quot;: &quot;tencent&quot;,<br>  &quot;SmsBYOAuthType&quot;: &quot;assume_role&quot;,<br>  &quot;SmsBYOSdkAppId&quot;: &quot;1400000000&quot;,<br>  &quot;SmsBYOSignName&quot;: &quot;签名&quot;,<br>  &quot;SmsBYOTemplateId&quot;: &quot;123456&quot;<br>}</li><li>function： 使用云函数作为短信发送通道，需配合 CloudFunction 参数使用</li></ul>
     */
    public void setSmsBYOType(String SmsBYOType) {
        this.SmsBYOType = SmsBYOType;
    }

    /**
     * Get <p>发送验证码的云函数名，当前仅支持 SendVerificationCode。</p><p>函数入参：</p><ul><li>Mobile：字符串（手机号，连续 E.164 格式，如 +8613800000000）</li><li>VerificationCode：字符串（验证码，如 123456）</li></ul><p>函数返回值：</p><ul><li>ErrorCode：int（0 表示成功，非 0 表示失败）</li><li>ErrorMessage：字符串（ErrorCode 非 0 时返回错误信息）</li></ul> 
     * @return SmsBYOFunctionName <p>发送验证码的云函数名，当前仅支持 SendVerificationCode。</p><p>函数入参：</p><ul><li>Mobile：字符串（手机号，连续 E.164 格式，如 +8613800000000）</li><li>VerificationCode：字符串（验证码，如 123456）</li></ul><p>函数返回值：</p><ul><li>ErrorCode：int（0 表示成功，非 0 表示失败）</li><li>ErrorMessage：字符串（ErrorCode 非 0 时返回错误信息）</li></ul>
     */
    public String getSmsBYOFunctionName() {
        return this.SmsBYOFunctionName;
    }

    /**
     * Set <p>发送验证码的云函数名，当前仅支持 SendVerificationCode。</p><p>函数入参：</p><ul><li>Mobile：字符串（手机号，连续 E.164 格式，如 +8613800000000）</li><li>VerificationCode：字符串（验证码，如 123456）</li></ul><p>函数返回值：</p><ul><li>ErrorCode：int（0 表示成功，非 0 表示失败）</li><li>ErrorMessage：字符串（ErrorCode 非 0 时返回错误信息）</li></ul>
     * @param SmsBYOFunctionName <p>发送验证码的云函数名，当前仅支持 SendVerificationCode。</p><p>函数入参：</p><ul><li>Mobile：字符串（手机号，连续 E.164 格式，如 +8613800000000）</li><li>VerificationCode：字符串（验证码，如 123456）</li></ul><p>函数返回值：</p><ul><li>ErrorCode：int（0 表示成功，非 0 表示失败）</li><li>ErrorMessage：字符串（ErrorCode 非 0 时返回错误信息）</li></ul>
     */
    public void setSmsBYOFunctionName(String SmsBYOFunctionName) {
        this.SmsBYOFunctionName = SmsBYOFunctionName;
    }

    /**
     * Get <p>Google 登录总开关。默认 false。关闭后 /authorize?provider=google 与 signInWithIdToken（google issuer）均不可用</p> 
     * @return ExternalGoogleEnabled <p>Google 登录总开关。默认 false。关闭后 /authorize?provider=google 与 signInWithIdToken（google issuer）均不可用</p>
     */
    public Boolean getExternalGoogleEnabled() {
        return this.ExternalGoogleEnabled;
    }

    /**
     * Set <p>Google 登录总开关。默认 false。关闭后 /authorize?provider=google 与 signInWithIdToken（google issuer）均不可用</p>
     * @param ExternalGoogleEnabled <p>Google 登录总开关。默认 false。关闭后 /authorize?provider=google 与 signInWithIdToken（google issuer）均不可用</p>
     */
    public void setExternalGoogleEnabled(Boolean ExternalGoogleEnabled) {
        this.ExternalGoogleEnabled = ExternalGoogleEnabled;
    }

    /**
     * Get <p>Google Cloud Console 创建的 OAuth Client ID（通常是 xxx.apps.googleusercontent.com）。</p> 
     * @return ExternalGoogleClientId <p>Google Cloud Console 创建的 OAuth Client ID（通常是 xxx.apps.googleusercontent.com）。</p>
     */
    public String getExternalGoogleClientId() {
        return this.ExternalGoogleClientId;
    }

    /**
     * Set <p>Google Cloud Console 创建的 OAuth Client ID（通常是 xxx.apps.googleusercontent.com）。</p>
     * @param ExternalGoogleClientId <p>Google Cloud Console 创建的 OAuth Client ID（通常是 xxx.apps.googleusercontent.com）。</p>
     */
    public void setExternalGoogleClientId(String ExternalGoogleClientId) {
        this.ExternalGoogleClientId = ExternalGoogleClientId;
    }

    /**
     * Get <p>Google Client Id对应的Client Secret（GOCSPX- 前缀）。</p> 
     * @return ExternalGoogleSecret <p>Google Client Id对应的Client Secret（GOCSPX- 前缀）。</p>
     */
    public String getExternalGoogleSecret() {
        return this.ExternalGoogleSecret;
    }

    /**
     * Set <p>Google Client Id对应的Client Secret（GOCSPX- 前缀）。</p>
     * @param ExternalGoogleSecret <p>Google Client Id对应的Client Secret（GOCSPX- 前缀）。</p>
     */
    public void setExternalGoogleSecret(String ExternalGoogleSecret) {
        this.ExternalGoogleSecret = ExternalGoogleSecret;
    }

    /**
     * Get <p>Google附加的Client ID。<br>在主 Client ID 之外，追加该 provider 可接受的其他 Client ID，用于 id_token 的 aud 校验白名单。仅 grant_type=id_token 登录（原生 SDK 登录）；授权码流程只用主 Client ID。<br>使用场景：<br>Web / iOS / Android 在 Google Cloud Console 是三个独立 OAuth Client，client_id 各不相同。原生端用 Google SDK 登录拿到的 id_token，其 aud 是平台自己的 client_id，不是 Web 端的。不配则报 Unacceptable audience in id_token。</p> 
     * @return ExternalGoogleAdditionalClientIds <p>Google附加的Client ID。<br>在主 Client ID 之外，追加该 provider 可接受的其他 Client ID，用于 id_token 的 aud 校验白名单。仅 grant_type=id_token 登录（原生 SDK 登录）；授权码流程只用主 Client ID。<br>使用场景：<br>Web / iOS / Android 在 Google Cloud Console 是三个独立 OAuth Client，client_id 各不相同。原生端用 Google SDK 登录拿到的 id_token，其 aud 是平台自己的 client_id，不是 Web 端的。不配则报 Unacceptable audience in id_token。</p>
     */
    public String getExternalGoogleAdditionalClientIds() {
        return this.ExternalGoogleAdditionalClientIds;
    }

    /**
     * Set <p>Google附加的Client ID。<br>在主 Client ID 之外，追加该 provider 可接受的其他 Client ID，用于 id_token 的 aud 校验白名单。仅 grant_type=id_token 登录（原生 SDK 登录）；授权码流程只用主 Client ID。<br>使用场景：<br>Web / iOS / Android 在 Google Cloud Console 是三个独立 OAuth Client，client_id 各不相同。原生端用 Google SDK 登录拿到的 id_token，其 aud 是平台自己的 client_id，不是 Web 端的。不配则报 Unacceptable audience in id_token。</p>
     * @param ExternalGoogleAdditionalClientIds <p>Google附加的Client ID。<br>在主 Client ID 之外，追加该 provider 可接受的其他 Client ID，用于 id_token 的 aud 校验白名单。仅 grant_type=id_token 登录（原生 SDK 登录）；授权码流程只用主 Client ID。<br>使用场景：<br>Web / iOS / Android 在 Google Cloud Console 是三个独立 OAuth Client，client_id 各不相同。原生端用 Google SDK 登录拿到的 id_token，其 aud 是平台自己的 client_id，不是 Web 端的。不配则报 Unacceptable audience in id_token。</p>
     */
    public void setExternalGoogleAdditionalClientIds(String ExternalGoogleAdditionalClientIds) {
        this.ExternalGoogleAdditionalClientIds = ExternalGoogleAdditionalClientIds;
    }

    /**
     * Get <p>Google跳过 OIDC id_token 的 nonce 校验。默认 false。仅当第三方端自身不回传 nonce 时才开，开启会削弱重放防护，生产不建议</p> 
     * @return ExternalGoogleSkipNonceCheck <p>Google跳过 OIDC id_token 的 nonce 校验。默认 false。仅当第三方端自身不回传 nonce 时才开，开启会削弱重放防护，生产不建议</p>
     */
    public Boolean getExternalGoogleSkipNonceCheck() {
        return this.ExternalGoogleSkipNonceCheck;
    }

    /**
     * Set <p>Google跳过 OIDC id_token 的 nonce 校验。默认 false。仅当第三方端自身不回传 nonce 时才开，开启会削弱重放防护，生产不建议</p>
     * @param ExternalGoogleSkipNonceCheck <p>Google跳过 OIDC id_token 的 nonce 校验。默认 false。仅当第三方端自身不回传 nonce 时才开，开启会削弱重放防护，生产不建议</p>
     */
    public void setExternalGoogleSkipNonceCheck(Boolean ExternalGoogleSkipNonceCheck) {
        this.ExternalGoogleSkipNonceCheck = ExternalGoogleSkipNonceCheck;
    }

    public AuthConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AuthConfig(AuthConfig source) {
        if (source.CustomOauthEnabled != null) {
            this.CustomOauthEnabled = new Boolean(source.CustomOauthEnabled);
        }
        if (source.DisableSignup != null) {
            this.DisableSignup = new Boolean(source.DisableSignup);
        }
        if (source.ExternalAnonymousUsersEnabled != null) {
            this.ExternalAnonymousUsersEnabled = new Boolean(source.ExternalAnonymousUsersEnabled);
        }
        if (source.ExternalAppleAdditionalClientIds != null) {
            this.ExternalAppleAdditionalClientIds = new String(source.ExternalAppleAdditionalClientIds);
        }
        if (source.ExternalAppleClientId != null) {
            this.ExternalAppleClientId = new String(source.ExternalAppleClientId);
        }
        if (source.ExternalAppleEnabled != null) {
            this.ExternalAppleEnabled = new Boolean(source.ExternalAppleEnabled);
        }
        if (source.ExternalAppleSecret != null) {
            this.ExternalAppleSecret = new String(source.ExternalAppleSecret);
        }
        if (source.ExternalEmailEnabled != null) {
            this.ExternalEmailEnabled = new Boolean(source.ExternalEmailEnabled);
        }
        if (source.ExternalEmailMagicLinkEnabled != null) {
            this.ExternalEmailMagicLinkEnabled = new Boolean(source.ExternalEmailMagicLinkEnabled);
        }
        if (source.ExternalPhoneEnabled != null) {
            this.ExternalPhoneEnabled = new Boolean(source.ExternalPhoneEnabled);
        }
        if (source.MailerAllowUnverifiedEmailSignIns != null) {
            this.MailerAllowUnverifiedEmailSignIns = new Boolean(source.MailerAllowUnverifiedEmailSignIns);
        }
        if (source.MailerAUTOCONFIRM != null) {
            this.MailerAUTOCONFIRM = new Boolean(source.MailerAUTOCONFIRM);
        }
        if (source.MailerOtpExp != null) {
            this.MailerOtpExp = new Long(source.MailerOtpExp);
        }
        if (source.MailerOtpLength != null) {
            this.MailerOtpLength = new Long(source.MailerOtpLength);
        }
        if (source.MailerSecureEmailChangeEnabled != null) {
            this.MailerSecureEmailChangeEnabled = new Boolean(source.MailerSecureEmailChangeEnabled);
        }
        if (source.RateLimitAnonymousUsers != null) {
            this.RateLimitAnonymousUsers = new Long(source.RateLimitAnonymousUsers);
        }
        if (source.RateLimitEmailSent != null) {
            this.RateLimitEmailSent = new Long(source.RateLimitEmailSent);
        }
        if (source.RateLimitOtp != null) {
            this.RateLimitOtp = new Long(source.RateLimitOtp);
        }
        if (source.RateLimitSmsSent != null) {
            this.RateLimitSmsSent = new Long(source.RateLimitSmsSent);
        }
        if (source.RateLimitTokenRefresh != null) {
            this.RateLimitTokenRefresh = new Long(source.RateLimitTokenRefresh);
        }
        if (source.RateLimitVerify != null) {
            this.RateLimitVerify = new Long(source.RateLimitVerify);
        }
        if (source.SmsAUTOCONFIRM != null) {
            this.SmsAUTOCONFIRM = new Boolean(source.SmsAUTOCONFIRM);
        }
        if (source.SmsOtpExp != null) {
            this.SmsOtpExp = new Long(source.SmsOtpExp);
        }
        if (source.SmsOtpLength != null) {
            this.SmsOtpLength = new Long(source.SmsOtpLength);
        }
        if (source.SmsProvider != null) {
            this.SmsProvider = new String(source.SmsProvider);
        }
        if (source.SmsTestOtp != null) {
            this.SmsTestOtp = new String(source.SmsTestOtp);
        }
        if (source.SmtpAdminEmail != null) {
            this.SmtpAdminEmail = new String(source.SmtpAdminEmail);
        }
        if (source.SmtpHeaders != null) {
            this.SmtpHeaders = new String(source.SmtpHeaders);
        }
        if (source.SmtpHost != null) {
            this.SmtpHost = new String(source.SmtpHost);
        }
        if (source.SmtpLoggingEnabled != null) {
            this.SmtpLoggingEnabled = new Boolean(source.SmtpLoggingEnabled);
        }
        if (source.SmtpMaxFrequency != null) {
            this.SmtpMaxFrequency = new Long(source.SmtpMaxFrequency);
        }
        if (source.SmtpPass != null) {
            this.SmtpPass = new String(source.SmtpPass);
        }
        if (source.SmtpPort != null) {
            this.SmtpPort = new Long(source.SmtpPort);
        }
        if (source.SmtpSenderName != null) {
            this.SmtpSenderName = new String(source.SmtpSenderName);
        }
        if (source.SmtpUser != null) {
            this.SmtpUser = new String(source.SmtpUser);
        }
        if (source.UriAllowList != null) {
            this.UriAllowList = new String(source.UriAllowList);
        }
        if (source.SecurityUpdatePwdCurrentPwd != null) {
            this.SecurityUpdatePwdCurrentPwd = new Boolean(source.SecurityUpdatePwdCurrentPwd);
        }
        if (source.ExternalAppleEmailOptional != null) {
            this.ExternalAppleEmailOptional = new Boolean(source.ExternalAppleEmailOptional);
        }
        if (source.SmsTestOtpValidUntil != null) {
            this.SmsTestOtpValidUntil = new String(source.SmsTestOtpValidUntil);
        }
        if (source.SmsBYOAuthType != null) {
            this.SmsBYOAuthType = new String(source.SmsBYOAuthType);
        }
        if (source.SmsBYOSecretId != null) {
            this.SmsBYOSecretId = new String(source.SmsBYOSecretId);
        }
        if (source.SmsBYOSecretKey != null) {
            this.SmsBYOSecretKey = new String(source.SmsBYOSecretKey);
        }
        if (source.SmsBYOCredentialKeyId != null) {
            this.SmsBYOCredentialKeyId = new String(source.SmsBYOCredentialKeyId);
        }
        if (source.SmsBYOSdkAppId != null) {
            this.SmsBYOSdkAppId = new String(source.SmsBYOSdkAppId);
        }
        if (source.SmsBYOSignName != null) {
            this.SmsBYOSignName = new String(source.SmsBYOSignName);
        }
        if (source.SmsBYOTemplateId != null) {
            this.SmsBYOTemplateId = new String(source.SmsBYOTemplateId);
        }
        if (source.SmsBYOSenderId != null) {
            this.SmsBYOSenderId = new String(source.SmsBYOSenderId);
        }
        if (source.SmsBYOTemplateExtendParam != null) {
            this.SmsBYOTemplateExtendParam = new String(source.SmsBYOTemplateExtendParam);
        }
        if (source.SmsBYOType != null) {
            this.SmsBYOType = new String(source.SmsBYOType);
        }
        if (source.SmsBYOFunctionName != null) {
            this.SmsBYOFunctionName = new String(source.SmsBYOFunctionName);
        }
        if (source.ExternalGoogleEnabled != null) {
            this.ExternalGoogleEnabled = new Boolean(source.ExternalGoogleEnabled);
        }
        if (source.ExternalGoogleClientId != null) {
            this.ExternalGoogleClientId = new String(source.ExternalGoogleClientId);
        }
        if (source.ExternalGoogleSecret != null) {
            this.ExternalGoogleSecret = new String(source.ExternalGoogleSecret);
        }
        if (source.ExternalGoogleAdditionalClientIds != null) {
            this.ExternalGoogleAdditionalClientIds = new String(source.ExternalGoogleAdditionalClientIds);
        }
        if (source.ExternalGoogleSkipNonceCheck != null) {
            this.ExternalGoogleSkipNonceCheck = new Boolean(source.ExternalGoogleSkipNonceCheck);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CustomOauthEnabled", this.CustomOauthEnabled);
        this.setParamSimple(map, prefix + "DisableSignup", this.DisableSignup);
        this.setParamSimple(map, prefix + "ExternalAnonymousUsersEnabled", this.ExternalAnonymousUsersEnabled);
        this.setParamSimple(map, prefix + "ExternalAppleAdditionalClientIds", this.ExternalAppleAdditionalClientIds);
        this.setParamSimple(map, prefix + "ExternalAppleClientId", this.ExternalAppleClientId);
        this.setParamSimple(map, prefix + "ExternalAppleEnabled", this.ExternalAppleEnabled);
        this.setParamSimple(map, prefix + "ExternalAppleSecret", this.ExternalAppleSecret);
        this.setParamSimple(map, prefix + "ExternalEmailEnabled", this.ExternalEmailEnabled);
        this.setParamSimple(map, prefix + "ExternalEmailMagicLinkEnabled", this.ExternalEmailMagicLinkEnabled);
        this.setParamSimple(map, prefix + "ExternalPhoneEnabled", this.ExternalPhoneEnabled);
        this.setParamSimple(map, prefix + "MailerAllowUnverifiedEmailSignIns", this.MailerAllowUnverifiedEmailSignIns);
        this.setParamSimple(map, prefix + "MailerAUTOCONFIRM", this.MailerAUTOCONFIRM);
        this.setParamSimple(map, prefix + "MailerOtpExp", this.MailerOtpExp);
        this.setParamSimple(map, prefix + "MailerOtpLength", this.MailerOtpLength);
        this.setParamSimple(map, prefix + "MailerSecureEmailChangeEnabled", this.MailerSecureEmailChangeEnabled);
        this.setParamSimple(map, prefix + "RateLimitAnonymousUsers", this.RateLimitAnonymousUsers);
        this.setParamSimple(map, prefix + "RateLimitEmailSent", this.RateLimitEmailSent);
        this.setParamSimple(map, prefix + "RateLimitOtp", this.RateLimitOtp);
        this.setParamSimple(map, prefix + "RateLimitSmsSent", this.RateLimitSmsSent);
        this.setParamSimple(map, prefix + "RateLimitTokenRefresh", this.RateLimitTokenRefresh);
        this.setParamSimple(map, prefix + "RateLimitVerify", this.RateLimitVerify);
        this.setParamSimple(map, prefix + "SmsAUTOCONFIRM", this.SmsAUTOCONFIRM);
        this.setParamSimple(map, prefix + "SmsOtpExp", this.SmsOtpExp);
        this.setParamSimple(map, prefix + "SmsOtpLength", this.SmsOtpLength);
        this.setParamSimple(map, prefix + "SmsProvider", this.SmsProvider);
        this.setParamSimple(map, prefix + "SmsTestOtp", this.SmsTestOtp);
        this.setParamSimple(map, prefix + "SmtpAdminEmail", this.SmtpAdminEmail);
        this.setParamSimple(map, prefix + "SmtpHeaders", this.SmtpHeaders);
        this.setParamSimple(map, prefix + "SmtpHost", this.SmtpHost);
        this.setParamSimple(map, prefix + "SmtpLoggingEnabled", this.SmtpLoggingEnabled);
        this.setParamSimple(map, prefix + "SmtpMaxFrequency", this.SmtpMaxFrequency);
        this.setParamSimple(map, prefix + "SmtpPass", this.SmtpPass);
        this.setParamSimple(map, prefix + "SmtpPort", this.SmtpPort);
        this.setParamSimple(map, prefix + "SmtpSenderName", this.SmtpSenderName);
        this.setParamSimple(map, prefix + "SmtpUser", this.SmtpUser);
        this.setParamSimple(map, prefix + "UriAllowList", this.UriAllowList);
        this.setParamSimple(map, prefix + "SecurityUpdatePwdCurrentPwd", this.SecurityUpdatePwdCurrentPwd);
        this.setParamSimple(map, prefix + "ExternalAppleEmailOptional", this.ExternalAppleEmailOptional);
        this.setParamSimple(map, prefix + "SmsTestOtpValidUntil", this.SmsTestOtpValidUntil);
        this.setParamSimple(map, prefix + "SmsBYOAuthType", this.SmsBYOAuthType);
        this.setParamSimple(map, prefix + "SmsBYOSecretId", this.SmsBYOSecretId);
        this.setParamSimple(map, prefix + "SmsBYOSecretKey", this.SmsBYOSecretKey);
        this.setParamSimple(map, prefix + "SmsBYOCredentialKeyId", this.SmsBYOCredentialKeyId);
        this.setParamSimple(map, prefix + "SmsBYOSdkAppId", this.SmsBYOSdkAppId);
        this.setParamSimple(map, prefix + "SmsBYOSignName", this.SmsBYOSignName);
        this.setParamSimple(map, prefix + "SmsBYOTemplateId", this.SmsBYOTemplateId);
        this.setParamSimple(map, prefix + "SmsBYOSenderId", this.SmsBYOSenderId);
        this.setParamSimple(map, prefix + "SmsBYOTemplateExtendParam", this.SmsBYOTemplateExtendParam);
        this.setParamSimple(map, prefix + "SmsBYOType", this.SmsBYOType);
        this.setParamSimple(map, prefix + "SmsBYOFunctionName", this.SmsBYOFunctionName);
        this.setParamSimple(map, prefix + "ExternalGoogleEnabled", this.ExternalGoogleEnabled);
        this.setParamSimple(map, prefix + "ExternalGoogleClientId", this.ExternalGoogleClientId);
        this.setParamSimple(map, prefix + "ExternalGoogleSecret", this.ExternalGoogleSecret);
        this.setParamSimple(map, prefix + "ExternalGoogleAdditionalClientIds", this.ExternalGoogleAdditionalClientIds);
        this.setParamSimple(map, prefix + "ExternalGoogleSkipNonceCheck", this.ExternalGoogleSkipNonceCheck);

    }
}

