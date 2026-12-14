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

public class Acl extends AbstractModel {

    /**
    * <p>访问权限ID</p>
    */
    @SerializedName("Id")
    @Expose
    private Long Id;

    /**
    * <p>访问权限名称</p>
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
    * <p>是否开启剪贴板文本（目前含图片）上行</p>
    */
    @SerializedName("AllowClipTextUp")
    @Expose
    private Boolean AllowClipTextUp;

    /**
    * <p>是否开启剪贴板文本（目前含图片）下行</p>
    */
    @SerializedName("AllowClipTextDown")
    @Expose
    private Boolean AllowClipTextDown;

    /**
    * <p>是否开启文件传输上传</p>
    */
    @SerializedName("AllowFileUp")
    @Expose
    private Boolean AllowFileUp;

    /**
    * <p>文件传输上传大小限制（预留参数，暂未启用）</p><p>单位：Byte</p>
    */
    @SerializedName("MaxFileUpSize")
    @Expose
    private Long MaxFileUpSize;

    /**
    * <p>是否开启文件传输下载</p>
    */
    @SerializedName("AllowFileDown")
    @Expose
    private Boolean AllowFileDown;

    /**
    * <p>文件传输下载大小限制（预留参数，暂未启用）</p><p>单位：Byte</p>
    */
    @SerializedName("MaxFileDownSize")
    @Expose
    private Long MaxFileDownSize;

    /**
    * <p>是否允许任意账号登录</p>
    */
    @SerializedName("AllowAnyAccount")
    @Expose
    private Boolean AllowAnyAccount;

    /**
    * <p>关联的用户列表</p>
    */
    @SerializedName("UserSet")
    @Expose
    private User [] UserSet;

    /**
    * <p>关联的用户组列表</p>
    */
    @SerializedName("UserGroupSet")
    @Expose
    private Group [] UserGroupSet;

    /**
    * <p>关联的资产列表</p>
    */
    @SerializedName("DeviceSet")
    @Expose
    private Device [] DeviceSet;

    /**
    * <p>关联的资产组列表</p>
    */
    @SerializedName("DeviceGroupSet")
    @Expose
    private Group [] DeviceGroupSet;

    /**
    * <p>关联的账号列表</p>
    */
    @SerializedName("AccountSet")
    @Expose
    private String [] AccountSet;

    /**
    * <p>关联的高危命令模板列表</p>
    */
    @SerializedName("CmdTemplateSet")
    @Expose
    private CmdTemplate [] CmdTemplateSet;

    /**
    * <p>是否开启 RDP 磁盘映射文件上传</p>
    */
    @SerializedName("AllowDiskFileUp")
    @Expose
    private Boolean AllowDiskFileUp;

    /**
    * <p>是否开启 RDP 磁盘映射文件下载</p>
    */
    @SerializedName("AllowDiskFileDown")
    @Expose
    private Boolean AllowDiskFileDown;

    /**
    * <p>是否开启 rz sz 文件上传</p>
    */
    @SerializedName("AllowShellFileUp")
    @Expose
    private Boolean AllowShellFileUp;

    /**
    * <p>是否开启 rz sz 文件下载</p>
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
    * <p>访问权限状态，1 - 已生效，2 - 未生效，3 - 已过期</p>
    */
    @SerializedName("Status")
    @Expose
    private Long Status;

    /**
    * <p>所属部门的信息</p>
    */
    @SerializedName("Department")
    @Expose
    private Department Department;

    /**
    * <p>是否允许使用访问串，默认允许</p>
    */
    @SerializedName("AllowAccessCredential")
    @Expose
    private Boolean AllowAccessCredential;

    /**
    * <p>关联的数据库高危命令列表</p>
    */
    @SerializedName("ACTemplateSet")
    @Expose
    private ACTemplate [] ACTemplateSet;

    /**
    * <p>关联的白命令命令</p>
    */
    @SerializedName("WhiteCmds")
    @Expose
    private String [] WhiteCmds;

    /**
    * <p>是否允许记录键盘</p>
    */
    @SerializedName("AllowKeyboardLogger")
    @Expose
    private Boolean AllowKeyboardLogger;

    /**
    * <p>关联的应用资产列表</p>
    */
    @SerializedName("AppAssetSet")
    @Expose
    private AppAsset [] AppAssetSet;

    /**
    * <p>权限类型 0-默认普通权限 1-工单权限,2-权限工单权限</p>
    */
    @SerializedName("AclType")
    @Expose
    private Long AclType;

    /**
    * <p>权限所属工单id</p>
    */
    @SerializedName("TicketId")
    @Expose
    private String TicketId;

    /**
    * <p>权限所属工单名称</p>
    */
    @SerializedName("TicketName")
    @Expose
    private String TicketName;

    /**
    * <p>访问串有效期最大时长，秒数，允许使用访问串时需大于0且必须为86400整数倍</p>
    */
    @SerializedName("MaxAccessCredentialDuration")
    @Expose
    private Long MaxAccessCredentialDuration;

    /**
     * Get <p>访问权限ID</p> 
     * @return Id <p>访问权限ID</p>
     */
    public Long getId() {
        return this.Id;
    }

    /**
     * Set <p>访问权限ID</p>
     * @param Id <p>访问权限ID</p>
     */
    public void setId(Long Id) {
        this.Id = Id;
    }

    /**
     * Get <p>访问权限名称</p> 
     * @return Name <p>访问权限名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>访问权限名称</p>
     * @param Name <p>访问权限名称</p>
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
     * Get <p>是否开启剪贴板文本（目前含图片）上行</p> 
     * @return AllowClipTextUp <p>是否开启剪贴板文本（目前含图片）上行</p>
     */
    public Boolean getAllowClipTextUp() {
        return this.AllowClipTextUp;
    }

    /**
     * Set <p>是否开启剪贴板文本（目前含图片）上行</p>
     * @param AllowClipTextUp <p>是否开启剪贴板文本（目前含图片）上行</p>
     */
    public void setAllowClipTextUp(Boolean AllowClipTextUp) {
        this.AllowClipTextUp = AllowClipTextUp;
    }

    /**
     * Get <p>是否开启剪贴板文本（目前含图片）下行</p> 
     * @return AllowClipTextDown <p>是否开启剪贴板文本（目前含图片）下行</p>
     */
    public Boolean getAllowClipTextDown() {
        return this.AllowClipTextDown;
    }

    /**
     * Set <p>是否开启剪贴板文本（目前含图片）下行</p>
     * @param AllowClipTextDown <p>是否开启剪贴板文本（目前含图片）下行</p>
     */
    public void setAllowClipTextDown(Boolean AllowClipTextDown) {
        this.AllowClipTextDown = AllowClipTextDown;
    }

    /**
     * Get <p>是否开启文件传输上传</p> 
     * @return AllowFileUp <p>是否开启文件传输上传</p>
     */
    public Boolean getAllowFileUp() {
        return this.AllowFileUp;
    }

    /**
     * Set <p>是否开启文件传输上传</p>
     * @param AllowFileUp <p>是否开启文件传输上传</p>
     */
    public void setAllowFileUp(Boolean AllowFileUp) {
        this.AllowFileUp = AllowFileUp;
    }

    /**
     * Get <p>文件传输上传大小限制（预留参数，暂未启用）</p><p>单位：Byte</p> 
     * @return MaxFileUpSize <p>文件传输上传大小限制（预留参数，暂未启用）</p><p>单位：Byte</p>
     */
    public Long getMaxFileUpSize() {
        return this.MaxFileUpSize;
    }

    /**
     * Set <p>文件传输上传大小限制（预留参数，暂未启用）</p><p>单位：Byte</p>
     * @param MaxFileUpSize <p>文件传输上传大小限制（预留参数，暂未启用）</p><p>单位：Byte</p>
     */
    public void setMaxFileUpSize(Long MaxFileUpSize) {
        this.MaxFileUpSize = MaxFileUpSize;
    }

    /**
     * Get <p>是否开启文件传输下载</p> 
     * @return AllowFileDown <p>是否开启文件传输下载</p>
     */
    public Boolean getAllowFileDown() {
        return this.AllowFileDown;
    }

    /**
     * Set <p>是否开启文件传输下载</p>
     * @param AllowFileDown <p>是否开启文件传输下载</p>
     */
    public void setAllowFileDown(Boolean AllowFileDown) {
        this.AllowFileDown = AllowFileDown;
    }

    /**
     * Get <p>文件传输下载大小限制（预留参数，暂未启用）</p><p>单位：Byte</p> 
     * @return MaxFileDownSize <p>文件传输下载大小限制（预留参数，暂未启用）</p><p>单位：Byte</p>
     */
    public Long getMaxFileDownSize() {
        return this.MaxFileDownSize;
    }

    /**
     * Set <p>文件传输下载大小限制（预留参数，暂未启用）</p><p>单位：Byte</p>
     * @param MaxFileDownSize <p>文件传输下载大小限制（预留参数，暂未启用）</p><p>单位：Byte</p>
     */
    public void setMaxFileDownSize(Long MaxFileDownSize) {
        this.MaxFileDownSize = MaxFileDownSize;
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
     * Get <p>关联的用户列表</p> 
     * @return UserSet <p>关联的用户列表</p>
     */
    public User [] getUserSet() {
        return this.UserSet;
    }

    /**
     * Set <p>关联的用户列表</p>
     * @param UserSet <p>关联的用户列表</p>
     */
    public void setUserSet(User [] UserSet) {
        this.UserSet = UserSet;
    }

    /**
     * Get <p>关联的用户组列表</p> 
     * @return UserGroupSet <p>关联的用户组列表</p>
     */
    public Group [] getUserGroupSet() {
        return this.UserGroupSet;
    }

    /**
     * Set <p>关联的用户组列表</p>
     * @param UserGroupSet <p>关联的用户组列表</p>
     */
    public void setUserGroupSet(Group [] UserGroupSet) {
        this.UserGroupSet = UserGroupSet;
    }

    /**
     * Get <p>关联的资产列表</p> 
     * @return DeviceSet <p>关联的资产列表</p>
     */
    public Device [] getDeviceSet() {
        return this.DeviceSet;
    }

    /**
     * Set <p>关联的资产列表</p>
     * @param DeviceSet <p>关联的资产列表</p>
     */
    public void setDeviceSet(Device [] DeviceSet) {
        this.DeviceSet = DeviceSet;
    }

    /**
     * Get <p>关联的资产组列表</p> 
     * @return DeviceGroupSet <p>关联的资产组列表</p>
     */
    public Group [] getDeviceGroupSet() {
        return this.DeviceGroupSet;
    }

    /**
     * Set <p>关联的资产组列表</p>
     * @param DeviceGroupSet <p>关联的资产组列表</p>
     */
    public void setDeviceGroupSet(Group [] DeviceGroupSet) {
        this.DeviceGroupSet = DeviceGroupSet;
    }

    /**
     * Get <p>关联的账号列表</p> 
     * @return AccountSet <p>关联的账号列表</p>
     */
    public String [] getAccountSet() {
        return this.AccountSet;
    }

    /**
     * Set <p>关联的账号列表</p>
     * @param AccountSet <p>关联的账号列表</p>
     */
    public void setAccountSet(String [] AccountSet) {
        this.AccountSet = AccountSet;
    }

    /**
     * Get <p>关联的高危命令模板列表</p> 
     * @return CmdTemplateSet <p>关联的高危命令模板列表</p>
     */
    public CmdTemplate [] getCmdTemplateSet() {
        return this.CmdTemplateSet;
    }

    /**
     * Set <p>关联的高危命令模板列表</p>
     * @param CmdTemplateSet <p>关联的高危命令模板列表</p>
     */
    public void setCmdTemplateSet(CmdTemplate [] CmdTemplateSet) {
        this.CmdTemplateSet = CmdTemplateSet;
    }

    /**
     * Get <p>是否开启 RDP 磁盘映射文件上传</p> 
     * @return AllowDiskFileUp <p>是否开启 RDP 磁盘映射文件上传</p>
     */
    public Boolean getAllowDiskFileUp() {
        return this.AllowDiskFileUp;
    }

    /**
     * Set <p>是否开启 RDP 磁盘映射文件上传</p>
     * @param AllowDiskFileUp <p>是否开启 RDP 磁盘映射文件上传</p>
     */
    public void setAllowDiskFileUp(Boolean AllowDiskFileUp) {
        this.AllowDiskFileUp = AllowDiskFileUp;
    }

    /**
     * Get <p>是否开启 RDP 磁盘映射文件下载</p> 
     * @return AllowDiskFileDown <p>是否开启 RDP 磁盘映射文件下载</p>
     */
    public Boolean getAllowDiskFileDown() {
        return this.AllowDiskFileDown;
    }

    /**
     * Set <p>是否开启 RDP 磁盘映射文件下载</p>
     * @param AllowDiskFileDown <p>是否开启 RDP 磁盘映射文件下载</p>
     */
    public void setAllowDiskFileDown(Boolean AllowDiskFileDown) {
        this.AllowDiskFileDown = AllowDiskFileDown;
    }

    /**
     * Get <p>是否开启 rz sz 文件上传</p> 
     * @return AllowShellFileUp <p>是否开启 rz sz 文件上传</p>
     */
    public Boolean getAllowShellFileUp() {
        return this.AllowShellFileUp;
    }

    /**
     * Set <p>是否开启 rz sz 文件上传</p>
     * @param AllowShellFileUp <p>是否开启 rz sz 文件上传</p>
     */
    public void setAllowShellFileUp(Boolean AllowShellFileUp) {
        this.AllowShellFileUp = AllowShellFileUp;
    }

    /**
     * Get <p>是否开启 rz sz 文件下载</p> 
     * @return AllowShellFileDown <p>是否开启 rz sz 文件下载</p>
     */
    public Boolean getAllowShellFileDown() {
        return this.AllowShellFileDown;
    }

    /**
     * Set <p>是否开启 rz sz 文件下载</p>
     * @param AllowShellFileDown <p>是否开启 rz sz 文件下载</p>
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
     * Get <p>访问权限状态，1 - 已生效，2 - 未生效，3 - 已过期</p> 
     * @return Status <p>访问权限状态，1 - 已生效，2 - 未生效，3 - 已过期</p>
     */
    public Long getStatus() {
        return this.Status;
    }

    /**
     * Set <p>访问权限状态，1 - 已生效，2 - 未生效，3 - 已过期</p>
     * @param Status <p>访问权限状态，1 - 已生效，2 - 未生效，3 - 已过期</p>
     */
    public void setStatus(Long Status) {
        this.Status = Status;
    }

    /**
     * Get <p>所属部门的信息</p> 
     * @return Department <p>所属部门的信息</p>
     */
    public Department getDepartment() {
        return this.Department;
    }

    /**
     * Set <p>所属部门的信息</p>
     * @param Department <p>所属部门的信息</p>
     */
    public void setDepartment(Department Department) {
        this.Department = Department;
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
     * Get <p>关联的数据库高危命令列表</p> 
     * @return ACTemplateSet <p>关联的数据库高危命令列表</p>
     */
    public ACTemplate [] getACTemplateSet() {
        return this.ACTemplateSet;
    }

    /**
     * Set <p>关联的数据库高危命令列表</p>
     * @param ACTemplateSet <p>关联的数据库高危命令列表</p>
     */
    public void setACTemplateSet(ACTemplate [] ACTemplateSet) {
        this.ACTemplateSet = ACTemplateSet;
    }

    /**
     * Get <p>关联的白命令命令</p> 
     * @return WhiteCmds <p>关联的白命令命令</p>
     */
    public String [] getWhiteCmds() {
        return this.WhiteCmds;
    }

    /**
     * Set <p>关联的白命令命令</p>
     * @param WhiteCmds <p>关联的白命令命令</p>
     */
    public void setWhiteCmds(String [] WhiteCmds) {
        this.WhiteCmds = WhiteCmds;
    }

    /**
     * Get <p>是否允许记录键盘</p> 
     * @return AllowKeyboardLogger <p>是否允许记录键盘</p>
     */
    public Boolean getAllowKeyboardLogger() {
        return this.AllowKeyboardLogger;
    }

    /**
     * Set <p>是否允许记录键盘</p>
     * @param AllowKeyboardLogger <p>是否允许记录键盘</p>
     */
    public void setAllowKeyboardLogger(Boolean AllowKeyboardLogger) {
        this.AllowKeyboardLogger = AllowKeyboardLogger;
    }

    /**
     * Get <p>关联的应用资产列表</p> 
     * @return AppAssetSet <p>关联的应用资产列表</p>
     */
    public AppAsset [] getAppAssetSet() {
        return this.AppAssetSet;
    }

    /**
     * Set <p>关联的应用资产列表</p>
     * @param AppAssetSet <p>关联的应用资产列表</p>
     */
    public void setAppAssetSet(AppAsset [] AppAssetSet) {
        this.AppAssetSet = AppAssetSet;
    }

    /**
     * Get <p>权限类型 0-默认普通权限 1-工单权限,2-权限工单权限</p> 
     * @return AclType <p>权限类型 0-默认普通权限 1-工单权限,2-权限工单权限</p>
     */
    public Long getAclType() {
        return this.AclType;
    }

    /**
     * Set <p>权限类型 0-默认普通权限 1-工单权限,2-权限工单权限</p>
     * @param AclType <p>权限类型 0-默认普通权限 1-工单权限,2-权限工单权限</p>
     */
    public void setAclType(Long AclType) {
        this.AclType = AclType;
    }

    /**
     * Get <p>权限所属工单id</p> 
     * @return TicketId <p>权限所属工单id</p>
     */
    public String getTicketId() {
        return this.TicketId;
    }

    /**
     * Set <p>权限所属工单id</p>
     * @param TicketId <p>权限所属工单id</p>
     */
    public void setTicketId(String TicketId) {
        this.TicketId = TicketId;
    }

    /**
     * Get <p>权限所属工单名称</p> 
     * @return TicketName <p>权限所属工单名称</p>
     */
    public String getTicketName() {
        return this.TicketName;
    }

    /**
     * Set <p>权限所属工单名称</p>
     * @param TicketName <p>权限所属工单名称</p>
     */
    public void setTicketName(String TicketName) {
        this.TicketName = TicketName;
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

    public Acl() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Acl(Acl source) {
        if (source.Id != null) {
            this.Id = new Long(source.Id);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.AllowDiskRedirect != null) {
            this.AllowDiskRedirect = new Boolean(source.AllowDiskRedirect);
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
        if (source.AllowAnyAccount != null) {
            this.AllowAnyAccount = new Boolean(source.AllowAnyAccount);
        }
        if (source.UserSet != null) {
            this.UserSet = new User[source.UserSet.length];
            for (int i = 0; i < source.UserSet.length; i++) {
                this.UserSet[i] = new User(source.UserSet[i]);
            }
        }
        if (source.UserGroupSet != null) {
            this.UserGroupSet = new Group[source.UserGroupSet.length];
            for (int i = 0; i < source.UserGroupSet.length; i++) {
                this.UserGroupSet[i] = new Group(source.UserGroupSet[i]);
            }
        }
        if (source.DeviceSet != null) {
            this.DeviceSet = new Device[source.DeviceSet.length];
            for (int i = 0; i < source.DeviceSet.length; i++) {
                this.DeviceSet[i] = new Device(source.DeviceSet[i]);
            }
        }
        if (source.DeviceGroupSet != null) {
            this.DeviceGroupSet = new Group[source.DeviceGroupSet.length];
            for (int i = 0; i < source.DeviceGroupSet.length; i++) {
                this.DeviceGroupSet[i] = new Group(source.DeviceGroupSet[i]);
            }
        }
        if (source.AccountSet != null) {
            this.AccountSet = new String[source.AccountSet.length];
            for (int i = 0; i < source.AccountSet.length; i++) {
                this.AccountSet[i] = new String(source.AccountSet[i]);
            }
        }
        if (source.CmdTemplateSet != null) {
            this.CmdTemplateSet = new CmdTemplate[source.CmdTemplateSet.length];
            for (int i = 0; i < source.CmdTemplateSet.length; i++) {
                this.CmdTemplateSet[i] = new CmdTemplate(source.CmdTemplateSet[i]);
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
        if (source.Status != null) {
            this.Status = new Long(source.Status);
        }
        if (source.Department != null) {
            this.Department = new Department(source.Department);
        }
        if (source.AllowAccessCredential != null) {
            this.AllowAccessCredential = new Boolean(source.AllowAccessCredential);
        }
        if (source.ACTemplateSet != null) {
            this.ACTemplateSet = new ACTemplate[source.ACTemplateSet.length];
            for (int i = 0; i < source.ACTemplateSet.length; i++) {
                this.ACTemplateSet[i] = new ACTemplate(source.ACTemplateSet[i]);
            }
        }
        if (source.WhiteCmds != null) {
            this.WhiteCmds = new String[source.WhiteCmds.length];
            for (int i = 0; i < source.WhiteCmds.length; i++) {
                this.WhiteCmds[i] = new String(source.WhiteCmds[i]);
            }
        }
        if (source.AllowKeyboardLogger != null) {
            this.AllowKeyboardLogger = new Boolean(source.AllowKeyboardLogger);
        }
        if (source.AppAssetSet != null) {
            this.AppAssetSet = new AppAsset[source.AppAssetSet.length];
            for (int i = 0; i < source.AppAssetSet.length; i++) {
                this.AppAssetSet[i] = new AppAsset(source.AppAssetSet[i]);
            }
        }
        if (source.AclType != null) {
            this.AclType = new Long(source.AclType);
        }
        if (source.TicketId != null) {
            this.TicketId = new String(source.TicketId);
        }
        if (source.TicketName != null) {
            this.TicketName = new String(source.TicketName);
        }
        if (source.MaxAccessCredentialDuration != null) {
            this.MaxAccessCredentialDuration = new Long(source.MaxAccessCredentialDuration);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "AllowDiskRedirect", this.AllowDiskRedirect);
        this.setParamSimple(map, prefix + "AllowClipFileUp", this.AllowClipFileUp);
        this.setParamSimple(map, prefix + "AllowClipFileDown", this.AllowClipFileDown);
        this.setParamSimple(map, prefix + "AllowClipTextUp", this.AllowClipTextUp);
        this.setParamSimple(map, prefix + "AllowClipTextDown", this.AllowClipTextDown);
        this.setParamSimple(map, prefix + "AllowFileUp", this.AllowFileUp);
        this.setParamSimple(map, prefix + "MaxFileUpSize", this.MaxFileUpSize);
        this.setParamSimple(map, prefix + "AllowFileDown", this.AllowFileDown);
        this.setParamSimple(map, prefix + "MaxFileDownSize", this.MaxFileDownSize);
        this.setParamSimple(map, prefix + "AllowAnyAccount", this.AllowAnyAccount);
        this.setParamArrayObj(map, prefix + "UserSet.", this.UserSet);
        this.setParamArrayObj(map, prefix + "UserGroupSet.", this.UserGroupSet);
        this.setParamArrayObj(map, prefix + "DeviceSet.", this.DeviceSet);
        this.setParamArrayObj(map, prefix + "DeviceGroupSet.", this.DeviceGroupSet);
        this.setParamArraySimple(map, prefix + "AccountSet.", this.AccountSet);
        this.setParamArrayObj(map, prefix + "CmdTemplateSet.", this.CmdTemplateSet);
        this.setParamSimple(map, prefix + "AllowDiskFileUp", this.AllowDiskFileUp);
        this.setParamSimple(map, prefix + "AllowDiskFileDown", this.AllowDiskFileDown);
        this.setParamSimple(map, prefix + "AllowShellFileUp", this.AllowShellFileUp);
        this.setParamSimple(map, prefix + "AllowShellFileDown", this.AllowShellFileDown);
        this.setParamSimple(map, prefix + "AllowFileDel", this.AllowFileDel);
        this.setParamSimple(map, prefix + "ValidateFrom", this.ValidateFrom);
        this.setParamSimple(map, prefix + "ValidateTo", this.ValidateTo);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamObj(map, prefix + "Department.", this.Department);
        this.setParamSimple(map, prefix + "AllowAccessCredential", this.AllowAccessCredential);
        this.setParamArrayObj(map, prefix + "ACTemplateSet.", this.ACTemplateSet);
        this.setParamArraySimple(map, prefix + "WhiteCmds.", this.WhiteCmds);
        this.setParamSimple(map, prefix + "AllowKeyboardLogger", this.AllowKeyboardLogger);
        this.setParamArrayObj(map, prefix + "AppAssetSet.", this.AppAssetSet);
        this.setParamSimple(map, prefix + "AclType", this.AclType);
        this.setParamSimple(map, prefix + "TicketId", this.TicketId);
        this.setParamSimple(map, prefix + "TicketName", this.TicketName);
        this.setParamSimple(map, prefix + "MaxAccessCredentialDuration", this.MaxAccessCredentialDuration);

    }
}

