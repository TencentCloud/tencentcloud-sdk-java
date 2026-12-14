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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AIAgentHostSandbox extends AbstractModel {

    /**
    * <p>流量沙箱插件安装状态</p><p>枚举值：</p><ul><li>UNINSTALL：未安装</li><li>INSTALLING：安装中</li><li>INSTALLED：已安装</li><li>INSTALL_FAIL：安装失败</li></ul>
    */
    @SerializedName("TrafficPluginInstallStatus")
    @Expose
    private String TrafficPluginInstallStatus;

    /**
    * <p>流量沙箱插件最近活跃时间</p>
    */
    @SerializedName("TrafficPluginActivityTime")
    @Expose
    private String TrafficPluginActivityTime;

    /**
    * <p>流量沙箱插件细分状态，安装失败时给出具体原因</p><p>枚举值：</p><ul><li>SUCCESS：成功</li><li>NOT_SUPPORT：cgroup/netns/内核不支持</li><li>CONTAINER_NOT_FOUND：容器未找到</li><li>REQUIRE_RESTART：需重启目标进程</li><li>CA_FAILED：CA 证书安装失败</li><li>EBPF_FAILED：eBPF 挂载失败</li><li>IPTABLE_FAILED：iptables 规则安装失败</li><li>REDIRECT_FAILED：重定向器失效</li></ul>
    */
    @SerializedName("TrafficPluginStatus")
    @Expose
    private String TrafficPluginStatus;

    /**
    * <p>流量沙箱插件状态文案（由细分状态按请求语言生成）</p>
    */
    @SerializedName("TrafficPluginMessage")
    @Expose
    private String TrafficPluginMessage;

    /**
    * <p>命令沙箱插件安装状态</p><p>枚举值：</p><ul><li>UNINSTALL：未安装</li><li>INSTALLING：安装中</li><li>INSTALLED：已安装</li><li>INSTALL_FAIL：安装失败</li></ul>
    */
    @SerializedName("CommandPluginInstallStatus")
    @Expose
    private String CommandPluginInstallStatus;

    /**
    * <p>流量沙箱自动 hook 开关，true：开启，false：关闭</p>
    */
    @SerializedName("AutoHookEnable")
    @Expose
    private Boolean AutoHookEnable;

    /**
    * <p>各沙箱模块统计（ACL/DLP/LLM_AUDIT）</p>
    */
    @SerializedName("ModuleStat")
    @Expose
    private SandboxHostStat [] ModuleStat;

    /**
     * Get <p>流量沙箱插件安装状态</p><p>枚举值：</p><ul><li>UNINSTALL：未安装</li><li>INSTALLING：安装中</li><li>INSTALLED：已安装</li><li>INSTALL_FAIL：安装失败</li></ul> 
     * @return TrafficPluginInstallStatus <p>流量沙箱插件安装状态</p><p>枚举值：</p><ul><li>UNINSTALL：未安装</li><li>INSTALLING：安装中</li><li>INSTALLED：已安装</li><li>INSTALL_FAIL：安装失败</li></ul>
     */
    public String getTrafficPluginInstallStatus() {
        return this.TrafficPluginInstallStatus;
    }

    /**
     * Set <p>流量沙箱插件安装状态</p><p>枚举值：</p><ul><li>UNINSTALL：未安装</li><li>INSTALLING：安装中</li><li>INSTALLED：已安装</li><li>INSTALL_FAIL：安装失败</li></ul>
     * @param TrafficPluginInstallStatus <p>流量沙箱插件安装状态</p><p>枚举值：</p><ul><li>UNINSTALL：未安装</li><li>INSTALLING：安装中</li><li>INSTALLED：已安装</li><li>INSTALL_FAIL：安装失败</li></ul>
     */
    public void setTrafficPluginInstallStatus(String TrafficPluginInstallStatus) {
        this.TrafficPluginInstallStatus = TrafficPluginInstallStatus;
    }

    /**
     * Get <p>流量沙箱插件最近活跃时间</p> 
     * @return TrafficPluginActivityTime <p>流量沙箱插件最近活跃时间</p>
     */
    public String getTrafficPluginActivityTime() {
        return this.TrafficPluginActivityTime;
    }

    /**
     * Set <p>流量沙箱插件最近活跃时间</p>
     * @param TrafficPluginActivityTime <p>流量沙箱插件最近活跃时间</p>
     */
    public void setTrafficPluginActivityTime(String TrafficPluginActivityTime) {
        this.TrafficPluginActivityTime = TrafficPluginActivityTime;
    }

    /**
     * Get <p>流量沙箱插件细分状态，安装失败时给出具体原因</p><p>枚举值：</p><ul><li>SUCCESS：成功</li><li>NOT_SUPPORT：cgroup/netns/内核不支持</li><li>CONTAINER_NOT_FOUND：容器未找到</li><li>REQUIRE_RESTART：需重启目标进程</li><li>CA_FAILED：CA 证书安装失败</li><li>EBPF_FAILED：eBPF 挂载失败</li><li>IPTABLE_FAILED：iptables 规则安装失败</li><li>REDIRECT_FAILED：重定向器失效</li></ul> 
     * @return TrafficPluginStatus <p>流量沙箱插件细分状态，安装失败时给出具体原因</p><p>枚举值：</p><ul><li>SUCCESS：成功</li><li>NOT_SUPPORT：cgroup/netns/内核不支持</li><li>CONTAINER_NOT_FOUND：容器未找到</li><li>REQUIRE_RESTART：需重启目标进程</li><li>CA_FAILED：CA 证书安装失败</li><li>EBPF_FAILED：eBPF 挂载失败</li><li>IPTABLE_FAILED：iptables 规则安装失败</li><li>REDIRECT_FAILED：重定向器失效</li></ul>
     */
    public String getTrafficPluginStatus() {
        return this.TrafficPluginStatus;
    }

    /**
     * Set <p>流量沙箱插件细分状态，安装失败时给出具体原因</p><p>枚举值：</p><ul><li>SUCCESS：成功</li><li>NOT_SUPPORT：cgroup/netns/内核不支持</li><li>CONTAINER_NOT_FOUND：容器未找到</li><li>REQUIRE_RESTART：需重启目标进程</li><li>CA_FAILED：CA 证书安装失败</li><li>EBPF_FAILED：eBPF 挂载失败</li><li>IPTABLE_FAILED：iptables 规则安装失败</li><li>REDIRECT_FAILED：重定向器失效</li></ul>
     * @param TrafficPluginStatus <p>流量沙箱插件细分状态，安装失败时给出具体原因</p><p>枚举值：</p><ul><li>SUCCESS：成功</li><li>NOT_SUPPORT：cgroup/netns/内核不支持</li><li>CONTAINER_NOT_FOUND：容器未找到</li><li>REQUIRE_RESTART：需重启目标进程</li><li>CA_FAILED：CA 证书安装失败</li><li>EBPF_FAILED：eBPF 挂载失败</li><li>IPTABLE_FAILED：iptables 规则安装失败</li><li>REDIRECT_FAILED：重定向器失效</li></ul>
     */
    public void setTrafficPluginStatus(String TrafficPluginStatus) {
        this.TrafficPluginStatus = TrafficPluginStatus;
    }

    /**
     * Get <p>流量沙箱插件状态文案（由细分状态按请求语言生成）</p> 
     * @return TrafficPluginMessage <p>流量沙箱插件状态文案（由细分状态按请求语言生成）</p>
     */
    public String getTrafficPluginMessage() {
        return this.TrafficPluginMessage;
    }

    /**
     * Set <p>流量沙箱插件状态文案（由细分状态按请求语言生成）</p>
     * @param TrafficPluginMessage <p>流量沙箱插件状态文案（由细分状态按请求语言生成）</p>
     */
    public void setTrafficPluginMessage(String TrafficPluginMessage) {
        this.TrafficPluginMessage = TrafficPluginMessage;
    }

    /**
     * Get <p>命令沙箱插件安装状态</p><p>枚举值：</p><ul><li>UNINSTALL：未安装</li><li>INSTALLING：安装中</li><li>INSTALLED：已安装</li><li>INSTALL_FAIL：安装失败</li></ul> 
     * @return CommandPluginInstallStatus <p>命令沙箱插件安装状态</p><p>枚举值：</p><ul><li>UNINSTALL：未安装</li><li>INSTALLING：安装中</li><li>INSTALLED：已安装</li><li>INSTALL_FAIL：安装失败</li></ul>
     */
    public String getCommandPluginInstallStatus() {
        return this.CommandPluginInstallStatus;
    }

    /**
     * Set <p>命令沙箱插件安装状态</p><p>枚举值：</p><ul><li>UNINSTALL：未安装</li><li>INSTALLING：安装中</li><li>INSTALLED：已安装</li><li>INSTALL_FAIL：安装失败</li></ul>
     * @param CommandPluginInstallStatus <p>命令沙箱插件安装状态</p><p>枚举值：</p><ul><li>UNINSTALL：未安装</li><li>INSTALLING：安装中</li><li>INSTALLED：已安装</li><li>INSTALL_FAIL：安装失败</li></ul>
     */
    public void setCommandPluginInstallStatus(String CommandPluginInstallStatus) {
        this.CommandPluginInstallStatus = CommandPluginInstallStatus;
    }

    /**
     * Get <p>流量沙箱自动 hook 开关，true：开启，false：关闭</p> 
     * @return AutoHookEnable <p>流量沙箱自动 hook 开关，true：开启，false：关闭</p>
     */
    public Boolean getAutoHookEnable() {
        return this.AutoHookEnable;
    }

    /**
     * Set <p>流量沙箱自动 hook 开关，true：开启，false：关闭</p>
     * @param AutoHookEnable <p>流量沙箱自动 hook 开关，true：开启，false：关闭</p>
     */
    public void setAutoHookEnable(Boolean AutoHookEnable) {
        this.AutoHookEnable = AutoHookEnable;
    }

    /**
     * Get <p>各沙箱模块统计（ACL/DLP/LLM_AUDIT）</p> 
     * @return ModuleStat <p>各沙箱模块统计（ACL/DLP/LLM_AUDIT）</p>
     */
    public SandboxHostStat [] getModuleStat() {
        return this.ModuleStat;
    }

    /**
     * Set <p>各沙箱模块统计（ACL/DLP/LLM_AUDIT）</p>
     * @param ModuleStat <p>各沙箱模块统计（ACL/DLP/LLM_AUDIT）</p>
     */
    public void setModuleStat(SandboxHostStat [] ModuleStat) {
        this.ModuleStat = ModuleStat;
    }

    public AIAgentHostSandbox() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIAgentHostSandbox(AIAgentHostSandbox source) {
        if (source.TrafficPluginInstallStatus != null) {
            this.TrafficPluginInstallStatus = new String(source.TrafficPluginInstallStatus);
        }
        if (source.TrafficPluginActivityTime != null) {
            this.TrafficPluginActivityTime = new String(source.TrafficPluginActivityTime);
        }
        if (source.TrafficPluginStatus != null) {
            this.TrafficPluginStatus = new String(source.TrafficPluginStatus);
        }
        if (source.TrafficPluginMessage != null) {
            this.TrafficPluginMessage = new String(source.TrafficPluginMessage);
        }
        if (source.CommandPluginInstallStatus != null) {
            this.CommandPluginInstallStatus = new String(source.CommandPluginInstallStatus);
        }
        if (source.AutoHookEnable != null) {
            this.AutoHookEnable = new Boolean(source.AutoHookEnable);
        }
        if (source.ModuleStat != null) {
            this.ModuleStat = new SandboxHostStat[source.ModuleStat.length];
            for (int i = 0; i < source.ModuleStat.length; i++) {
                this.ModuleStat[i] = new SandboxHostStat(source.ModuleStat[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TrafficPluginInstallStatus", this.TrafficPluginInstallStatus);
        this.setParamSimple(map, prefix + "TrafficPluginActivityTime", this.TrafficPluginActivityTime);
        this.setParamSimple(map, prefix + "TrafficPluginStatus", this.TrafficPluginStatus);
        this.setParamSimple(map, prefix + "TrafficPluginMessage", this.TrafficPluginMessage);
        this.setParamSimple(map, prefix + "CommandPluginInstallStatus", this.CommandPluginInstallStatus);
        this.setParamSimple(map, prefix + "AutoHookEnable", this.AutoHookEnable);
        this.setParamArrayObj(map, prefix + "ModuleStat.", this.ModuleStat);

    }
}

