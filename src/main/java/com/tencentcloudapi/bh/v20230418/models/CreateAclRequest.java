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
package com.tencentcloudapi.bh.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateAclRequest extends AbstractModel {

    /**
    * <p>权限名称，最大32字符，不能包含空白字符</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>是否开启磁盘映射</p>
    */
    @SerializedName("AllowDiskRedirect")
    @Expose
    private Boolean AllowDiskRedirect;

    /**
    * <p>是否允许任意账号登录</p>
    */
    @SerializedName("AllowAnyAccount")
    @Expose
    private Boolean AllowAnyAccount;

    /**
    * <p>是否开启剪贴板文件上行</p>
    */
    @SerializedName("AllowClipFileUp")
    @Expose
    private Boolean AllowClipFileUp;

    /**
    * <p>是否开启剪贴板文件下行</p>
    */
    @SerializedName("AllowClipFileDown")
    @Expose
    private Boolean AllowClipFileDown;

    /**
    * <p>是否开启剪贴板文本（含图片）上行</p>
    */
    @SerializedName("AllowClipTextUp")
    @Expose
    private Boolean AllowClipTextUp;

    /**
    * <p>是否开启剪贴板文本（含图片）下行</p>
    */
    @SerializedName("AllowClipTextDown")
    @Expose
    private Boolean AllowClipTextDown;

    /**
    * <p>是否开启 SFTP 文件上传</p>
    */
    @SerializedName("AllowFileUp")
    @Expose
    private Boolean AllowFileUp;

    /**
    * <p>文件传输上传大小限制（预留参数，目前暂未使用）</p><p>单位：Byte</p>
    */
    @SerializedName("MaxFileUpSize")
    @Expose
    private Long MaxFileUpSize;

    /**
    * <p>是否开启 SFTP 文件下载</p>
    */
    @SerializedName("AllowFileDown")
    @Expose
    private Boolean AllowFileDown;

    /**
    * <p>文件传输下载大小限制（预留参数，目前暂未使用）</p><p>单位：Byte</p>
    */
    @SerializedName("MaxFileDownSize")
    @Expose
    private Long MaxFileDownSize;

    /**
    * <p>关联的用户ID集合</p>
    */
    @SerializedName("UserIdSet")
    @Expose
    private Long [] UserIdSet;

    /**
    * <p>关联的用户组ID</p>
    */
    @SerializedName("UserGroupIdSet")
    @Expose
    private Long [] UserGroupIdSet;

    /**
    * <p>关联的资产ID集合</p>
    */
    @SerializedName("DeviceIdSet")
    @Expose
    private Long [] DeviceIdSet;

    /**
    * <p>关联的应用资产ID集合</p>
    */
    @SerializedName("AppAssetIdSet")
    @Expose
    private Long [] AppAssetIdSet;

    /**
    * <p>关联的资产组ID</p>
    */
    @SerializedName("DeviceGroupIdSet")
    @Expose
    private Long [] DeviceGroupIdSet;

    /**
    * <p>关联的账号</p>
    */
    @SerializedName("AccountSet")
    @Expose
    private String [] AccountSet;

    /**
    * <p>关联的高危命令模板ID</p>
    */
    @SerializedName("CmdTemplateIdSet")
    @Expose
    private Long [] CmdTemplateIdSet;

    /**
    * <p>关联高危DB模板ID</p>
    */
    @SerializedName("ACTemplateIdSet")
    @Expose
    private String [] ACTemplateIdSet;

    /**
    * <p>是否开启rdp磁盘映射文件上传</p>
    */
    @SerializedName("AllowDiskFileUp")
    @Expose
    private Boolean AllowDiskFileUp;

    /**
    * <p>是否开启rdp磁盘映射文件下载</p>
    */
    @SerializedName("AllowDiskFileDown")
    @Expose
    private Boolean AllowDiskFileDown;

    /**
    * <p>是否开启rz sz文件上传</p>
    */
    @SerializedName("AllowShellFileUp")
    @Expose
    private Boolean AllowShellFileUp;

    /**
    * <p>是否开启rz sz文件下载</p>
    */
    @SerializedName("AllowShellFileDown")
    @Expose
    private Boolean AllowShellFileDown;

    /**
    * <p>是否开启 SFTP 文件删除</p>
    */
    @SerializedName("AllowFileDel")
    @Expose
    private Boolean AllowFileDel;

    /**
    * <p>访问权限生效时间，如:&quot;2021-09-22T00:00:00+00:00&quot;<br>生效、失效时间不填则访问权限长期有效</p>
    */
    @SerializedName("ValidateFrom")
    @Expose
    private String ValidateFrom;

    /**
    * <p>访问权限失效时间，如:&quot;2021-09-23T00:00:00+00:00&quot;<br>生效、失效时间不填则访问权限长期有效</p>
    */
    @SerializedName("ValidateTo")
    @Expose
    private String ValidateTo;

    /**
    * <p>访问权限所属部门的ID</p>
    */
    @SerializedName("DepartmentId")
    @Expose
    private String DepartmentId;

    /**
    * <p>是否允许使用访问串，默认允许</p>
    */
    @SerializedName("AllowAccessCredential")
    @Expose
    private Boolean AllowAccessCredential;

    /**
    * <p>是否允许键盘记录</p>
    */
    @SerializedName("AllowKeyboardLogger")
    @Expose
    private Boolean AllowKeyboardLogger;

    /**
    * <p>访问串有效期最大时长，秒数，允许使用访问串时需大于0且必须为86400整数倍</p>
    */
    @SerializedName("MaxAccessCredentialDuration")
    @Expose
    private Long MaxAccessCredentialDuration;

    /**
     * Get <p>权限名称，最大32字符，不能包含空白字符</p> 
     * @return Name <p>权限名称，最大32字符，不能包含空白字符</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>权限名称，最大32字符，不能包含空白字符</p>
     * @param Name <p>权限名称，最大32字符，不能包含空白字符</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>是否开启磁盘映射</p> 
     * @return AllowDiskRedirect <p>是否开启磁盘映射</p>
     */
    public Boolean getAllowDiskRedirect() {
        return this.AllowDiskRedirect;
    }

    /**
     * Set <p>是否开启磁盘映射</p>
     * @param AllowDiskRedirect <p>是否开启磁盘映射</p>
     */
    public void setAllowDiskRedirect(Boolean AllowDiskRedirect) {
        this.AllowDiskRedirect = AllowDiskRedirect;
    }

    /**
     * Get <p>是否允许任意账号登录</p> 
     * @return AllowAnyAccount <p>是否允许任意账号登录</p>
     */
    public Boolean getAllowAnyAccount() {
        return this.AllowAnyAccount;
    }

    /**
     * Set <p>是否允许任意账号登录</p>
     * @param AllowAnyAccount <p>是否允许任意账号登录</p>
     */
    public void setAllowAnyAccount(Boolean AllowAnyAccount) {
        this.AllowAnyAccount = AllowAnyAccount;
    }

    /**
     * Get <p>是否开启剪贴板文件上行</p> 
     * @return AllowClipFileUp <p>是否开启剪贴板文件上行</p>
     */
    public Boolean getAllowClipFileUp() {
        return this.AllowClipFileUp;
    }

    /**
     * Set <p>是否开启剪贴板文件上行</p>
     * @param AllowClipFileUp <p>是否开启剪贴板文件上行</p>
     */
    public void setAllowClipFileUp(Boolean AllowClipFileUp) {
        this.AllowClipFileUp = AllowClipFileUp;
    }

    /**
     * Get <p>是否开启剪贴板文件下行</p> 
     * @return AllowClipFileDown <p>是否开启剪贴板文件下行</p>
     */
    public Boolean getAllowClipFileDown() {
        return this.AllowClipFileDown;
    }

    /**
     * Set <p>是否开启剪贴板文件下行</p>
     * @param AllowClipFileDown <p>是否开启剪贴板文件下行</p>
     */
    public void setAllowClipFileDown(Boolean AllowClipFileDown) {
        this.AllowClipFileDown = AllowClipFileDown;
    }

    /**
     * Get <p>是否开启剪贴板文本（含图片）上行</p> 
     * @return AllowClipTextUp <p>是否开启剪贴板文本（含图片）上行</p>
     */
    public Boolean getAllowClipTextUp() {
        return this.AllowClipTextUp;
    }

    /**
     * Set <p>是否开启剪贴板文本（含图片）上行</p>
     * @param AllowClipTextUp <p>是否开启剪贴板文本（含图片）上行</p>
     */
    public void setAllowClipTextUp(Boolean AllowClipTextUp) {
        this.AllowClipTextUp = AllowClipTextUp;
    }

    /**
     * Get <p>是否开启剪贴板文本（含图片）下行</p> 
     * @return AllowClipTextDown <p>是否开启剪贴板文本（含图片）下行</p>
     */
    public Boolean getAllowClipTextDown() {
        return this.AllowClipTextDown;
    }

    /**
     * Set <p>是否开启剪贴板文本（含图片）下行</p>
     * @param AllowClipTextDown <p>是否开启剪贴板文本（含图片）下行</p>
     */
    public void setAllowClipTextDown(Boolean AllowClipTextDown) {
        this.AllowClipTextDown = AllowClipTextDown;
    }

    /**
     * Get <p>是否开启 SFTP 文件上传</p> 
     * @return AllowFileUp <p>是否开启 SFTP 文件上传</p>
     */
    public Boolean getAllowFileUp() {
        return this.AllowFileUp;
    }

    /**
     * Set <p>是否开启 SFTP 文件上传</p>
     * @param AllowFileUp <p>是否开启 SFTP 文件上传</p>
     */
    public void setAllowFileUp(Boolean AllowFileUp) {
        this.AllowFileUp = AllowFileUp;
    }

    /**
     * Get <p>文件传输上传大小限制（预留参数，目前暂未使用）</p><p>单位：Byte</p> 
     * @return MaxFileUpSize <p>文件传输上传大小限制（预留参数，目前暂未使用）</p><p>单位：Byte</p>
     */
    public Long getMaxFileUpSize() {
        return this.MaxFileUpSize;
    }

    /**
     * Set <p>文件传输上传大小限制（预留参数，目前暂未使用）</p><p>单位：Byte</p>
     * @param MaxFileUpSize <p>文件传输上传大小限制（预留参数，目前暂未使用）</p><p>单位：Byte</p>
     */
    public void setMaxFileUpSize(Long MaxFileUpSize) {
        this.MaxFileUpSize = MaxFileUpSize;
    }

    /**
     * Get <p>是否开启 SFTP 文件下载</p> 
     * @return AllowFileDown <p>是否开启 SFTP 文件下载</p>
     */
    public Boolean getAllowFileDown() {
        return this.AllowFileDown;
    }

    /**
     * Set <p>是否开启 SFTP 文件下载</p>
     * @param AllowFileDown <p>是否开启 SFTP 文件下载</p>
     */
    public void setAllowFileDown(Boolean AllowFileDown) {
        this.AllowFileDown = AllowFileDown;
    }

    /**
     * Get <p>文件传输下载大小限制（预留参数，目前暂未使用）</p><p>单位：Byte</p> 
     * @return MaxFileDownSize <p>文件传输下载大小限制（预留参数，目前暂未使用）</p><p>单位：Byte</p>
     */
    public Long getMaxFileDownSize() {
        return this.MaxFileDownSize;
    }

    /**
     * Set <p>文件传输下载大小限制（预留参数，目前暂未使用）</p><p>单位：Byte</p>
     * @param MaxFileDownSize <p>文件传输下载大小限制（预留参数，目前暂未使用）</p><p>单位：Byte</p>
     */
    public void setMaxFileDownSize(Long MaxFileDownSize) {
        this.MaxFileDownSize = MaxFileDownSize;
    }

    /**
     * Get <p>关联的用户ID集合</p> 
     * @return UserIdSet <p>关联的用户ID集合</p>
     */
    public Long [] getUserIdSet() {
        return this.UserIdSet;
    }

    /**
     * Set <p>关联的用户ID集合</p>
     * @param UserIdSet <p>关联的用户ID集合</p>
     */
    public void setUserIdSet(Long [] UserIdSet) {
        this.UserIdSet = UserIdSet;
    }

    /**
     * Get <p>关联的用户组ID</p> 
     * @return UserGroupIdSet <p>关联的用户组ID</p>
     */
    public Long [] getUserGroupIdSet() {
        return this.UserGroupIdSet;
    }

    /**
     * Set <p>关联的用户组ID</p>
     * @param UserGroupIdSet <p>关联的用户组ID</p>
     */
    public void setUserGroupIdSet(Long [] UserGroupIdSet) {
        this.UserGroupIdSet = UserGroupIdSet;
    }

    /**
     * Get <p>关联的资产ID集合</p> 
     * @return DeviceIdSet <p>关联的资产ID集合</p>
     */
    public Long [] getDeviceIdSet() {
        return this.DeviceIdSet;
    }

    /**
     * Set <p>关联的资产ID集合</p>
     * @param DeviceIdSet <p>关联的资产ID集合</p>
     */
    public void setDeviceIdSet(Long [] DeviceIdSet) {
        this.DeviceIdSet = DeviceIdSet;
    }

    /**
     * Get <p>关联的应用资产ID集合</p> 
     * @return AppAssetIdSet <p>关联的应用资产ID集合</p>
     */
    public Long [] getAppAssetIdSet() {
        return this.AppAssetIdSet;
    }

    /**
     * Set <p>关联的应用资产ID集合</p>
     * @param AppAssetIdSet <p>关联的应用资产ID集合</p>
     */
    public void setAppAssetIdSet(Long [] AppAssetIdSet) {
        this.AppAssetIdSet = AppAssetIdSet;
    }

    /**
     * Get <p>关联的资产组ID</p> 
     * @return DeviceGroupIdSet <p>关联的资产组ID</p>
     */
    public Long [] getDeviceGroupIdSet() {
        return this.DeviceGroupIdSet;
    }

    /**
     * Set <p>关联的资产组ID</p>
     * @param DeviceGroupIdSet <p>关联的资产组ID</p>
     */
    public void setDeviceGroupIdSet(Long [] DeviceGroupIdSet) {
        this.DeviceGroupIdSet = DeviceGroupIdSet;
    }

    /**
     * Get <p>关联的账号</p> 
     * @return AccountSet <p>关联的账号</p>
     */
    public String [] getAccountSet() {
        return this.AccountSet;
    }

    /**
     * Set <p>关联的账号</p>
     * @param AccountSet <p>关联的账号</p>
     */
    public void setAccountSet(String [] AccountSet) {
        this.AccountSet = AccountSet;
    }

    /**
     * Get <p>关联的高危命令模板ID</p> 
     * @return CmdTemplateIdSet <p>关联的高危命令模板ID</p>
     */
    public Long [] getCmdTemplateIdSet() {
        return this.CmdTemplateIdSet;
    }

    /**
     * Set <p>关联的高危命令模板ID</p>
     * @param CmdTemplateIdSet <p>关联的高危命令模板ID</p>
     */
    public void setCmdTemplateIdSet(Long [] CmdTemplateIdSet) {
        this.CmdTemplateIdSet = CmdTemplateIdSet;
    }

    /**
     * Get <p>关联高危DB模板ID</p> 
     * @return ACTemplateIdSet <p>关联高危DB模板ID</p>
     */
    public String [] getACTemplateIdSet() {
        return this.ACTemplateIdSet;
    }

    /**
     * Set <p>关联高危DB模板ID</p>
     * @param ACTemplateIdSet <p>关联高危DB模板ID</p>
     */
    public void setACTemplateIdSet(String [] ACTemplateIdSet) {
        this.ACTemplateIdSet = ACTemplateIdSet;
    }

    /**
     * Get <p>是否开启rdp磁盘映射文件上传</p> 
     * @return AllowDiskFileUp <p>是否开启rdp磁盘映射文件上传</p>
     */
    public Boolean getAllowDiskFileUp() {
        return this.AllowDiskFileUp;
    }

    /**
     * Set <p>是否开启rdp磁盘映射文件上传</p>
     * @param AllowDiskFileUp <p>是否开启rdp磁盘映射文件上传</p>
     */
    public void setAllowDiskFileUp(Boolean AllowDiskFileUp) {
        this.AllowDiskFileUp = AllowDiskFileUp;
    }

    /**
     * Get <p>是否开启rdp磁盘映射文件下载</p> 
     * @return AllowDiskFileDown <p>是否开启rdp磁盘映射文件下载</p>
     */
    public Boolean getAllowDiskFileDown() {
        return this.AllowDiskFileDown;
    }

    /**
     * Set <p>是否开启rdp磁盘映射文件下载</p>
     * @param AllowDiskFileDown <p>是否开启rdp磁盘映射文件下载</p>
     */
    public void setAllowDiskFileDown(Boolean AllowDiskFileDown) {
        this.AllowDiskFileDown = AllowDiskFileDown;
    }

    /**
     * Get <p>是否开启rz sz文件上传</p> 
     * @return AllowShellFileUp <p>是否开启rz sz文件上传</p>
     */
    public Boolean getAllowShellFileUp() {
        return this.AllowShellFileUp;
    }

    /**
     * Set <p>是否开启rz sz文件上传</p>
     * @param AllowShellFileUp <p>是否开启rz sz文件上传</p>
     */
    public void setAllowShellFileUp(Boolean AllowShellFileUp) {
        this.AllowShellFileUp = AllowShellFileUp;
    }

    /**
     * Get <p>是否开启rz sz文件下载</p> 
     * @return AllowShellFileDown <p>是否开启rz sz文件下载</p>
     */
    public Boolean getAllowShellFileDown() {
        return this.AllowShellFileDown;
    }

    /**
     * Set <p>是否开启rz sz文件下载</p>
     * @param AllowShellFileDown <p>是否开启rz sz文件下载</p>
     */
    public void setAllowShellFileDown(Boolean AllowShellFileDown) {
        this.AllowShellFileDown = AllowShellFileDown;
    }

    /**
     * Get <p>是否开启 SFTP 文件删除</p> 
     * @return AllowFileDel <p>是否开启 SFTP 文件删除</p>
     */
    public Boolean getAllowFileDel() {
        return this.AllowFileDel;
    }

    /**
     * Set <p>是否开启 SFTP 文件删除</p>
     * @param AllowFileDel <p>是否开启 SFTP 文件删除</p>
     */
    public void setAllowFileDel(Boolean AllowFileDel) {
        this.AllowFileDel = AllowFileDel;
    }

    /**
     * Get <p>访问权限生效时间，如:&quot;2021-09-22T00:00:00+00:00&quot;<br>生效、失效时间不填则访问权限长期有效</p> 
     * @return ValidateFrom <p>访问权限生效时间，如:&quot;2021-09-22T00:00:00+00:00&quot;<br>生效、失效时间不填则访问权限长期有效</p>
     */
    public String getValidateFrom() {
        return this.ValidateFrom;
    }

    /**
     * Set <p>访问权限生效时间，如:&quot;2021-09-22T00:00:00+00:00&quot;<br>生效、失效时间不填则访问权限长期有效</p>
     * @param ValidateFrom <p>访问权限生效时间，如:&quot;2021-09-22T00:00:00+00:00&quot;<br>生效、失效时间不填则访问权限长期有效</p>
     */
    public void setValidateFrom(String ValidateFrom) {
        this.ValidateFrom = ValidateFrom;
    }

    /**
     * Get <p>访问权限失效时间，如:&quot;2021-09-23T00:00:00+00:00&quot;<br>生效、失效时间不填则访问权限长期有效</p> 
     * @return ValidateTo <p>访问权限失效时间，如:&quot;2021-09-23T00:00:00+00:00&quot;<br>生效、失效时间不填则访问权限长期有效</p>
     */
    public String getValidateTo() {
        return this.ValidateTo;
    }

    /**
     * Set <p>访问权限失效时间，如:&quot;2021-09-23T00:00:00+00:00&quot;<br>生效、失效时间不填则访问权限长期有效</p>
     * @param ValidateTo <p>访问权限失效时间，如:&quot;2021-09-23T00:00:00+00:00&quot;<br>生效、失效时间不填则访问权限长期有效</p>
     */
    public void setValidateTo(String ValidateTo) {
        this.ValidateTo = ValidateTo;
    }

    /**
     * Get <p>访问权限所属部门的ID</p> 
     * @return DepartmentId <p>访问权限所属部门的ID</p>
     */
    public String getDepartmentId() {
        return this.DepartmentId;
    }

    /**
     * Set <p>访问权限所属部门的ID</p>
     * @param DepartmentId <p>访问权限所属部门的ID</p>
     */
    public void setDepartmentId(String DepartmentId) {
        this.DepartmentId = DepartmentId;
    }

    /**
     * Get <p>是否允许使用访问串，默认允许</p> 
     * @return AllowAccessCredential <p>是否允许使用访问串，默认允许</p>
     */
    public Boolean getAllowAccessCredential() {
        return this.AllowAccessCredential;
    }

    /**
     * Set <p>是否允许使用访问串，默认允许</p>
     * @param AllowAccessCredential <p>是否允许使用访问串，默认允许</p>
     */
    public void setAllowAccessCredential(Boolean AllowAccessCredential) {
        this.AllowAccessCredential = AllowAccessCredential;
    }

    /**
     * Get <p>是否允许键盘记录</p> 
     * @return AllowKeyboardLogger <p>是否允许键盘记录</p>
     */
    public Boolean getAllowKeyboardLogger() {
        return this.AllowKeyboardLogger;
    }

    /**
     * Set <p>是否允许键盘记录</p>
     * @param AllowKeyboardLogger <p>是否允许键盘记录</p>
     */
    public void setAllowKeyboardLogger(Boolean AllowKeyboardLogger) {
        this.AllowKeyboardLogger = AllowKeyboardLogger;
    }

    /**
     * Get <p>访问串有效期最大时长，秒数，允许使用访问串时需大于0且必须为86400整数倍</p> 
     * @return MaxAccessCredentialDuration <p>访问串有效期最大时长，秒数，允许使用访问串时需大于0且必须为86400整数倍</p>
     */
    public Long getMaxAccessCredentialDuration() {
        return this.MaxAccessCredentialDuration;
    }

    /**
     * Set <p>访问串有效期最大时长，秒数，允许使用访问串时需大于0且必须为86400整数倍</p>
     * @param MaxAccessCredentialDuration <p>访问串有效期最大时长，秒数，允许使用访问串时需大于0且必须为86400整数倍</p>
     */
    public void setMaxAccessCredentialDuration(Long MaxAccessCredentialDuration) {
        this.MaxAccessCredentialDuration = MaxAccessCredentialDuration;
    }

    public CreateAclRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateAclRequest(CreateAclRequest source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.AllowDiskRedirect != null) {
            this.AllowDiskRedirect = new Boolean(source.AllowDiskRedirect);
        }
        if (source.AllowAnyAccount != null) {
            this.AllowAnyAccount = new Boolean(source.AllowAnyAccount);
        }
        if (source.AllowClipFileUp != null) {
            this.AllowClipFileUp = new Boolean(source.AllowClipFileUp);
        }
        if (source.AllowClipFileDown != null) {
            this.AllowClipFileDown = new Boolean(source.AllowClipFileDown);
        }
        if (source.AllowClipTextUp != null) {
            this.AllowClipTextUp = new Boolean(source.AllowClipTextUp);
        }
        if (source.AllowClipTextDown != null) {
            this.AllowClipTextDown = new Boolean(source.AllowClipTextDown);
        }
        if (source.AllowFileUp != null) {
            this.AllowFileUp = new Boolean(source.AllowFileUp);
        }
        if (source.MaxFileUpSize != null) {
            this.MaxFileUpSize = new Long(source.MaxFileUpSize);
        }
        if (source.AllowFileDown != null) {
            this.AllowFileDown = new Boolean(source.AllowFileDown);
        }
        if (source.MaxFileDownSize != null) {
            this.MaxFileDownSize = new Long(source.MaxFileDownSize);
        }
        if (source.UserIdSet != null) {
            this.UserIdSet = new Long[source.UserIdSet.length];
            for (int i = 0; i < source.UserIdSet.length; i++) {
                this.UserIdSet[i] = new Long(source.UserIdSet[i]);
            }
        }
        if (source.UserGroupIdSet != null) {
            this.UserGroupIdSet = new Long[source.UserGroupIdSet.length];
            for (int i = 0; i < source.UserGroupIdSet.length; i++) {
                this.UserGroupIdSet[i] = new Long(source.UserGroupIdSet[i]);
            }
        }
        if (source.DeviceIdSet != null) {
            this.DeviceIdSet = new Long[source.DeviceIdSet.length];
            for (int i = 0; i < source.DeviceIdSet.length; i++) {
                this.DeviceIdSet[i] = new Long(source.DeviceIdSet[i]);
            }
        }
        if (source.AppAssetIdSet != null) {
            this.AppAssetIdSet = new Long[source.AppAssetIdSet.length];
            for (int i = 0; i < source.AppAssetIdSet.length; i++) {
                this.AppAssetIdSet[i] = new Long(source.AppAssetIdSet[i]);
            }
        }
        if (source.DeviceGroupIdSet != null) {
            this.DeviceGroupIdSet = new Long[source.DeviceGroupIdSet.length];
            for (int i = 0; i < source.DeviceGroupIdSet.length; i++) {
                this.DeviceGroupIdSet[i] = new Long(source.DeviceGroupIdSet[i]);
            }
        }
        if (source.AccountSet != null) {
            this.AccountSet = new String[source.AccountSet.length];
            for (int i = 0; i < source.AccountSet.length; i++) {
                this.AccountSet[i] = new String(source.AccountSet[i]);
            }
        }
        if (source.CmdTemplateIdSet != null) {
            this.CmdTemplateIdSet = new Long[source.CmdTemplateIdSet.length];
            for (int i = 0; i < source.CmdTemplateIdSet.length; i++) {
                this.CmdTemplateIdSet[i] = new Long(source.CmdTemplateIdSet[i]);
            }
        }
        if (source.ACTemplateIdSet != null) {
            this.ACTemplateIdSet = new String[source.ACTemplateIdSet.length];
            for (int i = 0; i < source.ACTemplateIdSet.length; i++) {
                this.ACTemplateIdSet[i] = new String(source.ACTemplateIdSet[i]);
            }
        }
        if (source.AllowDiskFileUp != null) {
            this.AllowDiskFileUp = new Boolean(source.AllowDiskFileUp);
        }
        if (source.AllowDiskFileDown != null) {
            this.AllowDiskFileDown = new Boolean(source.AllowDiskFileDown);
        }
        if (source.AllowShellFileUp != null) {
            this.AllowShellFileUp = new Boolean(source.AllowShellFileUp);
        }
        if (source.AllowShellFileDown != null) {
            this.AllowShellFileDown = new Boolean(source.AllowShellFileDown);
        }
        if (source.AllowFileDel != null) {
            this.AllowFileDel = new Boolean(source.AllowFileDel);
        }
        if (source.ValidateFrom != null) {
            this.ValidateFrom = new String(source.ValidateFrom);
        }
        if (source.ValidateTo != null) {
            this.ValidateTo = new String(source.ValidateTo);
        }
        if (source.DepartmentId != null) {
            this.DepartmentId = new String(source.DepartmentId);
        }
        if (source.AllowAccessCredential != null) {
            this.AllowAccessCredential = new Boolean(source.AllowAccessCredential);
        }
        if (source.AllowKeyboardLogger != null) {
            this.AllowKeyboardLogger = new Boolean(source.AllowKeyboardLogger);
        }
        if (source.MaxAccessCredentialDuration != null) {
            this.MaxAccessCredentialDuration = new Long(source.MaxAccessCredentialDuration);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "AllowDiskRedirect", this.AllowDiskRedirect);
        this.setParamSimple(map, prefix + "AllowAnyAccount", this.AllowAnyAccount);
        this.setParamSimple(map, prefix + "AllowClipFileUp", this.AllowClipFileUp);
        this.setParamSimple(map, prefix + "AllowClipFileDown", this.AllowClipFileDown);
        this.setParamSimple(map, prefix + "AllowClipTextUp", this.AllowClipTextUp);
        this.setParamSimple(map, prefix + "AllowClipTextDown", this.AllowClipTextDown);
        this.setParamSimple(map, prefix + "AllowFileUp", this.AllowFileUp);
        this.setParamSimple(map, prefix + "MaxFileUpSize", this.MaxFileUpSize);
        this.setParamSimple(map, prefix + "AllowFileDown", this.AllowFileDown);
        this.setParamSimple(map, prefix + "MaxFileDownSize", this.MaxFileDownSize);
        this.setParamArraySimple(map, prefix + "UserIdSet.", this.UserIdSet);
        this.setParamArraySimple(map, prefix + "UserGroupIdSet.", this.UserGroupIdSet);
        this.setParamArraySimple(map, prefix + "DeviceIdSet.", this.DeviceIdSet);
        this.setParamArraySimple(map, prefix + "AppAssetIdSet.", this.AppAssetIdSet);
        this.setParamArraySimple(map, prefix + "DeviceGroupIdSet.", this.DeviceGroupIdSet);
        this.setParamArraySimple(map, prefix + "AccountSet.", this.AccountSet);
        this.setParamArraySimple(map, prefix + "CmdTemplateIdSet.", this.CmdTemplateIdSet);
        this.setParamArraySimple(map, prefix + "ACTemplateIdSet.", this.ACTemplateIdSet);
        this.setParamSimple(map, prefix + "AllowDiskFileUp", this.AllowDiskFileUp);
        this.setParamSimple(map, prefix + "AllowDiskFileDown", this.AllowDiskFileDown);
        this.setParamSimple(map, prefix + "AllowShellFileUp", this.AllowShellFileUp);
        this.setParamSimple(map, prefix + "AllowShellFileDown", this.AllowShellFileDown);
        this.setParamSimple(map, prefix + "AllowFileDel", this.AllowFileDel);
        this.setParamSimple(map, prefix + "ValidateFrom", this.ValidateFrom);
        this.setParamSimple(map, prefix + "ValidateTo", this.ValidateTo);
        this.setParamSimple(map, prefix + "DepartmentId", this.DepartmentId);
        this.setParamSimple(map, prefix + "AllowAccessCredential", this.AllowAccessCredential);
        this.setParamSimple(map, prefix + "AllowKeyboardLogger", this.AllowKeyboardLogger);
        this.setParamSimple(map, prefix + "MaxAccessCredentialDuration", this.MaxAccessCredentialDuration);

    }
}

