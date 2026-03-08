import React, {useEffect, useState} from 'react'
import styles from './ProfilePage.module.scss'
import {getProfile, updateAvatar, updateProfile} from '../../../api/profileApi'
import {token} from '../../../utils/token'
import defaultAvatar from '../assets/default-avatar.png';
import {deleteImage, uploadAvatar} from "../../../api/uploadApi";
import toast from "react-hot-toast";
import {FaEdit, FaCamera, FaMapMarkerAlt, FaPhone, FaUser, FaEnvelope} from "react-icons/fa";
import { Spin } from 'antd';
import {useNavigate} from "react-router-dom";
import clsx from "clsx";
import {logout} from "../../../redux/slices/authSlice";
import {useDispatch} from "react-redux";

export default function ProfilePage() {
    const navigate =  useNavigate();
    const dispatch = useDispatch();

    const [profile, setProfile] = useState({
        fullName: "",
        phone: "",
        address: "",
        avatarUrl: defaultAvatar,
    })
    const [editing, setEditing] = useState(false)
    const [isUploading, setIsUploading] = useState(false)

    const sidebarItems = [
        {label: 'Hồ sơ cá nhân', path: '/profile'},
        {label: 'Lịch sử đơn hàng', path: '/order-history'},
    ]

    const selectedSidebarItemIndex = 0

    useEffect(() => {
        const fetchProfile = async () => {
            const data = await getProfile()
            if (data.avatarUrl) {
                setProfile(data)
            } else {
                setProfile({
                    ...data,
                    avatarUrl: defaultAvatar,
                })
            }

            if (data.status === 'INCOMPLETED') {
                setEditing(true)
                toast.dismissAll()
                toast('Vui lòng hoàn thiện hồ sơ để không bị gián đoạn trải nghiệm mua hàng', {
                    duration: Infinity,
                    id: 'complete-profile-toast',
                    style: {
                        borderRadius: '12px',
                        background: '#333',
                        color: '#fff',
                        fontSize: '15px',
                    },
                })
            }
        }
        fetchProfile()

        return () => {
            toast.dismiss('complete-profile-toast')
        }
    }, [])

    const handleAvatarChange = async (e) => {
        toast.loading('Đang tải ảnh lên...', { duration: 0 })

        const file = e.target.files[0]
        if (!file) return

        setIsUploading(true)

        setProfile({
            ...profile,
            avatarUrl: URL.createObjectURL(file),
        })

        try {
            if (profile.avatarPublicId) {
                await deleteImage(profile.avatarPublicId)
            }

            const response = await uploadAvatar(file)

            const updatedProfile = await updateAvatar({
                avatarUrl: response.secure_url,
                avatarPublicId: response.public_id,
            })

            setProfile(updatedProfile)
            toast.dismiss()
            toast.success('Cập nhật ảnh đại diện thành công')
        } catch (err) {
            toast.dismiss()
            toast.error('Cập nhật thất bại. Thử lại sau')
        } finally {
            setIsUploading(false)
        }
    }

    const handleSave = async () => {
        toast.dismiss()
        if (!profile.fullName?.trim()) return toast.error('Vui lòng nhập họ và tên')
        if (!profile.phone?.trim()) return toast.error('Vui lòng nhập số điện thoại')
        if (!profile.address?.trim()) return toast.error('Vui lòng nhập địa chỉ')

        toast.loading('Đang lưu thông tin...', {
            id: 'update-info',
            duration: 0,
        });

        try {
            const payload = {
                fullName: profile.fullName,
                phone: profile.phone,
                address: profile.address,
            }

            const data = await updateProfile(payload)
            setProfile(data.avatarUrl ? data : {...data, avatarUrl: defaultAvatar})
            setEditing(false)

            toast.dismiss()
            toast.success('Lưu thành công')
        } catch (err) {

        } finally {
            toast.dismiss('update-info')
        }
    }

    const handleLogout = () => {
        localStorage.removeItem('token')
        dispatch(logout())
        navigate('/login')
    }

    return (
        <div className={styles.container}>
            <div className={styles.layout}>

                {/* SIDEBAR */}
                <aside className={styles.sidebar}>
                    {sidebarItems.length > 0 && sidebarItems.map((item, i) => {
                        return (
                            <div className={clsx(styles.menuItem, selectedSidebarItemIndex === i ? styles.active : '')}
                                 onClick={() => navigate(item.path)}
                            >
                                {item.label}
                            </div>
                        )
                    })}
                    <div className={styles.menuItem} onClick={handleLogout}>Đăng xuất</div>
                </aside>

                {/* CONTENT */}
                <div className={styles.content}>

                    <div className={styles.card}>

                        {/* AVATAR */}
                        <div className={styles.avatarSection}>
                            <img src={profile.avatarUrl} alt="avatar" className={styles.avatar} />

                            <label className={styles.cameraBtn}>
                                <input type="file" accept="image/*" onChange={handleAvatarChange} />
                                <FaCamera />
                            </label>

                            {isUploading && (
                                <div className={styles.overlay}>
                                    <Spin />
                                </div>
                            )}
                        </div>

                        <h2 className={styles.name}>{profile.fullName || "Chưa cập nhật"}</h2>

                        {/* EMAIL */}
                        <div className={styles.field}>
                            <div className={styles.fieldLeft}>
                                <FaEnvelope />
                                <label>Email</label>
                            </div>
                            <span>{token.getEmail()}</span>
                        </div>

                        {/* NAME */}
                        <div className={styles.field}>
                            <div className={styles.fieldLeft}>
                                <FaUser />
                                <label>Họ và tên</label>
                            </div>

                            {editing ? (
                                <input
                                    value={profile.fullName}
                                    onChange={(e) =>
                                        setProfile({...profile, fullName: e.target.value})
                                    }
                                />
                            ) : (
                                <span>{profile.fullName}</span>
                            )}
                        </div>

                        {/* PHONE */}
                        <div className={styles.field}>
                            <div className={styles.fieldLeft}>
                                <FaPhone />
                                <label>Số điện thoại</label>
                            </div>

                            {editing ? (
                                <input
                                    value={profile.phone}
                                    onChange={(e) =>
                                        setProfile({...profile, phone: e.target.value})
                                    }
                                />
                            ) : (
                                <span>{profile.phone}</span>
                            )}
                        </div>

                        {/* ADDRESS */}
                        <div className={styles.field}>
                            <div className={styles.fieldLeft}>
                                <FaMapMarkerAlt />
                                <label>Địa chỉ</label>
                            </div>

                            {editing ? (
                                <textarea
                                    rows={3}
                                    value={profile.address}
                                    onChange={(e) =>
                                        setProfile({...profile, address: e.target.value})
                                    }
                                />
                            ) : (
                                <span>{profile.address}</span>
                            )}
                        </div>

                        {/* BUTTONS */}
                        <div className={styles.actions}>
                            {editing ? (
                                <>
                                    <button className={styles.saveBtn} onClick={handleSave}>
                                        Cập nhật thông tin
                                    </button>

                                    <button
                                        className={styles.cancelBtn}
                                        onClick={() => setEditing(false)}
                                    >
                                        Hủy bỏ
                                    </button>
                                </>
                            ) : (
                                <button
                                    className={styles.editBtn}
                                    onClick={() => setEditing(true)}
                                >
                                    <FaEdit /> Chỉnh sửa
                                </button>
                            )}
                        </div>

                    </div>

                </div>
            </div>
        </div>
    )
}